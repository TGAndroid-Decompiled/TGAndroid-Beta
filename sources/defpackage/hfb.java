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
public final class hfb implements CameraView.CameraViewDelegate, ed, kjc, xcb, rv7, f9d, deb {
    public final byte a;
    public final rgb b;

    public hfb(rgb rgbVar, byte b) {
        this.a = b;
        this.b = rgbVar;
    }

    @Override
    public final void a(qh4 qh4Var) {
        zcb zcbVar;
        tr6 tr6Var;
        if (qh4Var != null && (zcbVar = this.b.L1) != null && (tr6Var = zcbVar.a1) != null) {
            qh4Var.c(new sq3(tr6Var));
        }
    }

    @Override
    public final void b(float f) {
        rgb rgbVar = this.b;
        wfb wfbVar = rgbVar.C0;
        if (wfbVar != null) {
            rgbVar.U1 = f;
            wfbVar.setZoom(f);
        }
        rgbVar.j0(true);
    }

    @Override
    public final void c(final teb tebVar, final boolean z, final boolean z2, boolean z3, final boolean z4, final TLRPC.InputPeer inputPeer, final int i, pdb pdbVar, final lbb lbbVar) {
        int i2 = 0;
        switch (this.a) {
            case 11:
                ArrayList arrayList = tebVar.b;
                rgb rgbVar = this.b;
                if (rgbVar.L1 != null) {
                    rgbVar.Y0.x(5, true);
                    rgbVar.L1.E0 = tebVar;
                    int i3 = rgbVar.c;
                    int i4 = xeb.a;
                    SerializedData serializedData = new SerializedData(true);
                    xeb.c(serializedData, tebVar);
                    SerializedData serializedData2 = new SerializedData(serializedData.length());
                    serializedData.cleanup();
                    xeb.c(serializedData2, tebVar);
                    fg7.s1(i3).Y3.edit().putString("story_privacy2", Utilities.f(serializedData2.toByteArray())).apply();
                    serializedData2.cleanup();
                    zcb zcbVar = rgbVar.L1;
                    zcbVar.G0 = z3;
                    zcbVar.H0 = z2;
                    zcbVar.F0.clear();
                    rgbVar.L1.F0.addAll(arrayList);
                    zcb zcbVar2 = rgbVar.L1;
                    zcbVar2.l = true;
                    zcbVar2.v0 = inputPeer;
                    ArrayList arrayList2 = rgbVar.I1;
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        while (i2 < size) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            zcb zcbVar3 = (zcb) obj;
                            zcbVar3.E0 = tebVar;
                            ArrayList arrayList3 = zcbVar3.F0;
                            zcbVar3.G0 = z3;
                            zcbVar3.H0 = z2;
                            arrayList3.clear();
                            arrayList3.addAll(arrayList);
                            zcbVar3.l = true;
                            zcbVar3.v0 = inputPeer;
                        }
                    }
                    rgbVar.g(new pdb(rgbVar, pdbVar, (byte) 5));
                    return;
                }
                return;
            default:
                String[] strArr = z4 ? new String[0] : new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
                final rgb rgbVar2 = this.b;
                g1f.b(strArr, strArr, new phc() {
                    @Override
                    public final void a(Object obj2) {
                        boolean z5;
                        final boolean z6;
                        TLRPC.InputPeer inputPeer2;
                        long e;
                        final rgb rgbVar3 = rgb.this;
                        int i5 = rgbVar3.c;
                        boolean booleanValue = ((Boolean) obj2).booleanValue();
                        final lbb lbbVar2 = lbbVar;
                        if (!booleanValue) {
                            lbbVar2.run();
                            return;
                        }
                        wfb wfbVar = rgbVar3.C0;
                        if (wfbVar != null && !wfbVar.isFrontface()) {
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
                            e = yfc.h(i5).e();
                        }
                        final long j = e;
                        tL_startLive.privacy_rules.addAll(tebVar.b);
                        tL_startLive.random_id = Utilities.b.nextLong();
                        final boolean z7 = z4;
                        tL_startLive.rtmp_stream = z7;
                        tL_startLive.messages_enabled = Boolean.valueOf(z);
                        tL_startLive.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(i5).sendRequest(tL_startLive, new RequestDelegate() {
                            @Override
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                gl.d3(new g1b(rgb.this, tLObject, tL_startLive, z7, j, z6, tL_error, lbbVar2));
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
        rgb rgbVar = this.b;
        String B = rgbVar.B();
        String str = null;
        if (TextUtils.equals(B, rgbVar.E())) {
            B = null;
        }
        if (rgbVar.g0 == 0) {
            str = B;
        }
        rgbVar.e0(str);
        g9d g9dVar = rgbVar.W0;
        if (g9dVar != null) {
            rgbVar.U1 = 0.0f;
            g9dVar.b(false, 0.0f);
        }
        rgbVar.m0(true);
    }

    @Override
    public final b8d q0(View view, b8d b8dVar) {
        kt5 I0 = gl.I0(b8dVar, false);
        int i = I0.a;
        rgb rgbVar = this.b;
        rgbVar.Z = i;
        rgbVar.a0 = I0.b;
        rgbVar.b0 = I0.c;
        rgbVar.c0 = I0.d;
        rgbVar.n.requestLayout();
        return b8d.b;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        zcb zcbVar = null;
        rgb rgbVar = this.b;
        switch (b) {
            case 1:
                rgbVar.getClass();
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    rgbVar.b.startActivity(intent);
                    return;
                } catch (Exception e) {
                    zd4.g(e, true);
                    return;
                }
            case 2:
            case 4:
            case 7:
            case 8:
            default:
                zcb zcbVar2 = rgbVar.L1;
                if (zcbVar2 != null && !zcbVar2.g && ((!zcbVar2.n || zcbVar2.u) && zcbVar2.c)) {
                    fg7.s1(rgbVar.c).O1().w.b(rgbVar.L1);
                    rgbVar.L1 = null;
                } else {
                    zcbVar = zcbVar2;
                }
                if (zcbVar != null && (zcbVar.o || zcbVar.g || (zcbVar.n && !zcbVar.u))) {
                    rgbVar.p(true);
                    return;
                } else {
                    rgbVar.J(0, true);
                    return;
                }
            case 3:
                rgbVar.getClass();
                try {
                    Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                    rgbVar.b.startActivity(intent2);
                    return;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    return;
                }
            case 5:
                try {
                    Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                    rgbVar.b.startActivity(intent3);
                    return;
                } catch (Exception e3) {
                    zd4.g(e3, true);
                    return;
                }
            case 6:
                rgbVar.getClass();
                try {
                    Intent intent4 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent4.setData(Uri.parse("package:" + a.b.getPackageName()));
                    rgbVar.b.startActivity(intent4);
                    return;
                } catch (Exception e4) {
                    zd4.g(e4, true);
                    return;
                }
            case 9:
                int i2 = rgbVar.c;
                zcb zcbVar3 = rgbVar.L1;
                if (zcbVar3 != null) {
                    zcbVar3.D0 = fg7.s1(i2).l5();
                    rgbVar.W1 = !rgbVar.L1.c;
                    rgbVar.g(null);
                    rgbVar.j();
                    rgbVar.k();
                    rgbVar.x();
                    zcb zcbVar4 = rgbVar.L1;
                    zcbVar4.i(true);
                    zcbVar4.C0 = rgbVar.d1.getText();
                    rgbVar.L1 = null;
                    rgbVar.W(zcbVar4, true);
                    hs3 hs3Var = fg7.s1(i2).O1().w;
                    if (zcbVar4.c) {
                        hs3Var.d(zcbVar4);
                    } else {
                        ArrayList arrayList = hs3Var.b;
                        if (!zcbVar4.u) {
                            hs3Var.e(zcbVar4);
                            zcbVar4.b = Utilities.b.nextLong();
                            gs3 gs3Var = new gs3(zcbVar4);
                            arrayList.remove(zcbVar4);
                            arrayList.add(0, zcbVar4);
                            hs3Var.a(gs3Var);
                        }
                    }
                    rgbVar.J(0, true);
                    return;
                }
                return;
        }
    }
}
