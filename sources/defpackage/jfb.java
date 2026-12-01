package defpackage;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public final class jfb implements CameraView.CameraViewDelegate, ed, njc, adb, uv7, i9d, geb {
    public final byte a;
    public final ugb b;

    public jfb(ugb ugbVar, byte b) {
        this.a = b;
        this.b = ugbVar;
    }

    @Override
    public final void a(rh4 rh4Var) {
        cdb cdbVar;
        ur6 ur6Var;
        if (rh4Var != null && (cdbVar = this.b.L1) != null && (ur6Var = cdbVar.a1) != null) {
            rh4Var.c(new tq3(ur6Var));
        }
    }

    @Override
    public final void b(float f) {
        ugb ugbVar = this.b;
        zfb zfbVar = ugbVar.C0;
        if (zfbVar != null) {
            ugbVar.U1 = f;
            zfbVar.setZoom(f);
        }
        ugbVar.j0(true);
    }

    @Override
    public final void c(final web webVar, final boolean z, final boolean z2, boolean z3, final boolean z4, final TLRPC.InputPeer inputPeer, final int i, sdb sdbVar, final ubb ubbVar) {
        int i2 = 0;
        switch (this.a) {
            case 11:
                ArrayList arrayList = webVar.b;
                ugb ugbVar = this.b;
                if (ugbVar.L1 != null) {
                    ugbVar.Y0.x(5, true);
                    ugbVar.L1.E0 = webVar;
                    int i3 = ugbVar.c;
                    int i4 = afb.a;
                    SerializedData serializedData = new SerializedData(true);
                    afb.c(serializedData, webVar);
                    SerializedData serializedData2 = new SerializedData(serializedData.length());
                    serializedData.cleanup();
                    afb.c(serializedData2, webVar);
                    fg7.s1(i3).Y3.edit().putString("story_privacy2", Utilities.f(serializedData2.toByteArray())).apply();
                    serializedData2.cleanup();
                    cdb cdbVar = ugbVar.L1;
                    cdbVar.G0 = z3;
                    cdbVar.H0 = z2;
                    cdbVar.F0.clear();
                    ugbVar.L1.F0.addAll(arrayList);
                    cdb cdbVar2 = ugbVar.L1;
                    cdbVar2.l = true;
                    cdbVar2.v0 = inputPeer;
                    ArrayList arrayList2 = ugbVar.I1;
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        while (i2 < size) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            cdb cdbVar3 = (cdb) obj;
                            cdbVar3.E0 = webVar;
                            ArrayList arrayList3 = cdbVar3.F0;
                            cdbVar3.G0 = z3;
                            cdbVar3.H0 = z2;
                            arrayList3.clear();
                            arrayList3.addAll(arrayList);
                            cdbVar3.l = true;
                            cdbVar3.v0 = inputPeer;
                        }
                    }
                    ugbVar.g(new sdb(ugbVar, sdbVar, (byte) 5));
                    return;
                }
                return;
            default:
                String[] strArr = z4 ? new String[0] : new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
                final ugb ugbVar2 = this.b;
                j1f.b(strArr, strArr, new shc() {
                    @Override
                    public final void a(Object obj2) {
                        boolean z5;
                        final boolean z6;
                        TLRPC.InputPeer inputPeer2;
                        long e;
                        final ugb ugbVar3 = ugb.this;
                        int i5 = ugbVar3.c;
                        boolean booleanValue = ((Boolean) obj2).booleanValue();
                        final ubb ubbVar2 = ubbVar;
                        if (!booleanValue) {
                            ubbVar2.run();
                            return;
                        }
                        zfb zfbVar = ugbVar3.C0;
                        if (zfbVar != null && !zfbVar.isFrontface()) {
                            z6 = false;
                            z5 = true;
                        } else {
                            z5 = true;
                            z6 = true;
                        }
                        final TL_stories.TL_startLive tL_startLive = new TL_stories.TL_startLive();
                        tL_startLive.noforwards = z2 ^ z5;
                        TLRPC.InputPeer inputPeer3 = inputPeer;
                        if (inputPeer3 == null) {
                            inputPeer2 = new TLRPC.TL_inputPeerSelf();
                        } else {
                            inputPeer2 = inputPeer3;
                        }
                        tL_startLive.peer = inputPeer2;
                        if (inputPeer3 != null && !(inputPeer3 instanceof TLRPC.TL_inputPeerSelf)) {
                            e = bh3.m(inputPeer3);
                        } else {
                            e = bgc.h(i5).e();
                        }
                        final long j = e;
                        tL_startLive.privacy_rules.addAll(webVar.b);
                        tL_startLive.random_id = Utilities.b.nextLong();
                        final boolean z7 = z4;
                        tL_startLive.rtmp_stream = z7;
                        tL_startLive.messages_enabled = Boolean.valueOf(z);
                        tL_startLive.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(i5).sendRequest(tL_startLive, new RequestDelegate() {
                            @Override
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                gl.d3(new j1b(ugb.this, tLObject, tL_startLive, z7, j, z6, tL_error, ubbVar2));
                            }
                        });
                    }
                });
                return;
        }
    }

    @Override
    public final Bitmap h(BitmapFactory.Options options) {
        return BitmapFactory.decodeFile(this.b.L1.L.getAbsolutePath(), options);
    }

    @Override
    public final void onCameraInit() {
        ugb ugbVar = this.b;
        String B = ugbVar.B();
        String str = null;
        if (TextUtils.equals(B, ugbVar.E())) {
            B = null;
        }
        if (ugbVar.g0 == 0) {
            str = B;
        }
        ugbVar.e0(str);
        j9d j9dVar = ugbVar.W0;
        if (j9dVar != null) {
            ugbVar.U1 = 0.0f;
            j9dVar.b(false, 0.0f);
        }
        ugbVar.m0(true);
    }

    @Override
    public final e8d q0(View view, e8d e8dVar) {
        lt5 I0 = gl.I0(e8dVar, false);
        int i = I0.a;
        ugb ugbVar = this.b;
        ugbVar.Z = i;
        ugbVar.a0 = I0.b;
        ugbVar.b0 = I0.c;
        ugbVar.c0 = I0.d;
        ugbVar.n.requestLayout();
        return e8d.b;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        cdb cdbVar = null;
        ugb ugbVar = this.b;
        switch (b) {
            case 1:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    ugbVar.b.startActivity(intent);
                    return;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            case 2:
            case 4:
            case 7:
            case 8:
            default:
                cdb cdbVar2 = ugbVar.L1;
                if (cdbVar2 != null && !cdbVar2.g && ((!cdbVar2.n || cdbVar2.u) && cdbVar2.c)) {
                    fg7.s1(ugbVar.c).O1().w.b(ugbVar.L1);
                    ugbVar.L1 = null;
                } else {
                    cdbVar = cdbVar2;
                }
                if (cdbVar != null && (cdbVar.o || cdbVar.g || (cdbVar.n && !cdbVar.u))) {
                    ugbVar.p(true);
                    return;
                } else {
                    ugbVar.J(0, true);
                    return;
                }
            case 3:
                try {
                    Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                    ugbVar.b.startActivity(intent2);
                    return;
                } catch (Exception e2) {
                    ae4.g(e2, true);
                    return;
                }
            case 5:
                try {
                    Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                    ugbVar.b.startActivity(intent3);
                    return;
                } catch (Exception e3) {
                    ae4.g(e3, true);
                    return;
                }
            case 6:
                try {
                    Intent intent4 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent4.setData(Uri.parse("package:" + a.b.getPackageName()));
                    ugbVar.b.startActivity(intent4);
                    return;
                } catch (Exception e4) {
                    ae4.g(e4, true);
                    return;
                }
            case 9:
                int i2 = ugbVar.c;
                cdb cdbVar3 = ugbVar.L1;
                if (cdbVar3 != null) {
                    cdbVar3.D0 = fg7.s1(i2).l5();
                    ugbVar.W1 = !ugbVar.L1.c;
                    ugbVar.g(null);
                    ugbVar.j();
                    ugbVar.k();
                    ugbVar.x();
                    cdb cdbVar4 = ugbVar.L1;
                    cdbVar4.i(true);
                    cdbVar4.C0 = ugbVar.d1.getText();
                    ugbVar.L1 = null;
                    ugbVar.W(cdbVar4, true);
                    is3 is3Var = fg7.s1(i2).O1().w;
                    if (cdbVar4.c) {
                        is3Var.d(cdbVar4);
                    } else {
                        ArrayList arrayList = is3Var.b;
                        if (!cdbVar4.u) {
                            is3Var.e(cdbVar4);
                            cdbVar4.b = Utilities.b.nextLong();
                            hs3 hs3Var = new hs3(cdbVar4);
                            arrayList.remove(cdbVar4);
                            arrayList.add(0, cdbVar4);
                            is3Var.a(hs3Var);
                        }
                    }
                    ugbVar.J(0, true);
                    return;
                }
                return;
        }
    }
}
