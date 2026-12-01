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
public final class lfb implements CameraView.CameraViewDelegate, ed, qjc, bdb, vv7, j9d, heb {
    public final byte a;
    public final vgb b;

    public lfb(vgb vgbVar, byte b) {
        this.a = b;
        this.b = vgbVar;
    }

    @Override
    public final void a(qh4 qh4Var) {
        ddb ddbVar;
        tr6 tr6Var;
        if (qh4Var != null && (ddbVar = this.b.L1) != null && (tr6Var = ddbVar.a1) != null) {
            qh4Var.c(new sq3(tr6Var));
        }
    }

    @Override
    public final void b(float f) {
        vgb vgbVar = this.b;
        agb agbVar = vgbVar.C0;
        if (agbVar != null) {
            vgbVar.U1 = f;
            agbVar.setZoom(f);
        }
        vgbVar.j0(true);
    }

    @Override
    public final void c(final xeb xebVar, final boolean z, final boolean z2, boolean z3, final boolean z4, final TLRPC.InputPeer inputPeer, final int i, pdb pdbVar, final pbb pbbVar) {
        int i2 = 0;
        switch (this.a) {
            case 11:
                ArrayList arrayList = xebVar.b;
                vgb vgbVar = this.b;
                if (vgbVar.L1 != null) {
                    vgbVar.Y0.x(5, true);
                    vgbVar.L1.E0 = xebVar;
                    int i3 = vgbVar.c;
                    int i4 = bfb.a;
                    SerializedData serializedData = new SerializedData(true);
                    bfb.c(serializedData, xebVar);
                    SerializedData serializedData2 = new SerializedData(serializedData.length());
                    serializedData.cleanup();
                    bfb.c(serializedData2, xebVar);
                    fg7.s1(i3).Y3.edit().putString("story_privacy2", Utilities.f(serializedData2.toByteArray())).apply();
                    serializedData2.cleanup();
                    ddb ddbVar = vgbVar.L1;
                    ddbVar.G0 = z3;
                    ddbVar.H0 = z2;
                    ddbVar.F0.clear();
                    vgbVar.L1.F0.addAll(arrayList);
                    ddb ddbVar2 = vgbVar.L1;
                    ddbVar2.l = true;
                    ddbVar2.v0 = inputPeer;
                    ArrayList arrayList2 = vgbVar.I1;
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        while (i2 < size) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            ddb ddbVar3 = (ddb) obj;
                            ddbVar3.E0 = xebVar;
                            ArrayList arrayList3 = ddbVar3.F0;
                            ddbVar3.G0 = z3;
                            ddbVar3.H0 = z2;
                            arrayList3.clear();
                            arrayList3.addAll(arrayList);
                            ddbVar3.l = true;
                            ddbVar3.v0 = inputPeer;
                        }
                    }
                    vgbVar.g(new pdb(vgbVar, pdbVar, (byte) 6));
                    return;
                }
                return;
            default:
                String[] strArr = z4 ? new String[0] : new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
                final vgb vgbVar2 = this.b;
                k1f.b(strArr, strArr, new vhc() {
                    @Override
                    public final void a(Object obj2) {
                        boolean z5;
                        final boolean z6;
                        TLRPC.InputPeer inputPeer2;
                        long e;
                        final vgb vgbVar3 = vgb.this;
                        int i5 = vgbVar3.c;
                        boolean booleanValue = ((Boolean) obj2).booleanValue();
                        final pbb pbbVar2 = pbbVar;
                        if (!booleanValue) {
                            pbbVar2.run();
                            return;
                        }
                        agb agbVar = vgbVar3.C0;
                        if (agbVar != null && !agbVar.isFrontface()) {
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
                            e = dgc.h(i5).e();
                        }
                        final long j = e;
                        tL_startLive.privacy_rules.addAll(xebVar.b);
                        tL_startLive.random_id = Utilities.b.nextLong();
                        final boolean z7 = z4;
                        tL_startLive.rtmp_stream = z7;
                        tL_startLive.messages_enabled = Boolean.valueOf(z);
                        tL_startLive.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(i5).sendRequest(tL_startLive, new RequestDelegate() {
                            @Override
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                gl.d3(new k1b(vgb.this, tLObject, tL_startLive, z7, j, z6, tL_error, pbbVar2));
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
        vgb vgbVar = this.b;
        String B = vgbVar.B();
        String str = null;
        if (TextUtils.equals(B, vgbVar.E())) {
            B = null;
        }
        if (vgbVar.g0 == 0) {
            str = B;
        }
        vgbVar.e0(str);
        k9d k9dVar = vgbVar.W0;
        if (k9dVar != null) {
            vgbVar.U1 = 0.0f;
            k9dVar.b(false, 0.0f);
        }
        vgbVar.m0(true);
    }

    @Override
    public final f8d q0(View view, f8d f8dVar) {
        kt5 I0 = gl.I0(f8dVar, false);
        int i = I0.a;
        vgb vgbVar = this.b;
        vgbVar.Z = i;
        vgbVar.a0 = I0.b;
        vgbVar.b0 = I0.c;
        vgbVar.c0 = I0.d;
        vgbVar.n.requestLayout();
        return f8d.b;
    }

    @Override
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        ddb ddbVar = null;
        vgb vgbVar = this.b;
        switch (b) {
            case 1:
                vgbVar.getClass();
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    vgbVar.b.startActivity(intent);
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
                ddb ddbVar2 = vgbVar.L1;
                if (ddbVar2 != null && !ddbVar2.g && ((!ddbVar2.n || ddbVar2.u) && ddbVar2.c)) {
                    fg7.s1(vgbVar.c).O1().w.b(vgbVar.L1);
                    vgbVar.L1 = null;
                } else {
                    ddbVar = ddbVar2;
                }
                if (ddbVar != null && (ddbVar.o || ddbVar.g || (ddbVar.n && !ddbVar.u))) {
                    vgbVar.p(true);
                    return;
                } else {
                    vgbVar.J(0, true);
                    return;
                }
            case 3:
                vgbVar.getClass();
                try {
                    Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                    vgbVar.b.startActivity(intent2);
                    return;
                } catch (Exception e2) {
                    zd4.g(e2, true);
                    return;
                }
            case 5:
                try {
                    Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                    vgbVar.b.startActivity(intent3);
                    return;
                } catch (Exception e3) {
                    zd4.g(e3, true);
                    return;
                }
            case 6:
                vgbVar.getClass();
                try {
                    Intent intent4 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent4.setData(Uri.parse("package:" + a.b.getPackageName()));
                    vgbVar.b.startActivity(intent4);
                    return;
                } catch (Exception e4) {
                    zd4.g(e4, true);
                    return;
                }
            case 9:
                int i2 = vgbVar.c;
                ddb ddbVar3 = vgbVar.L1;
                if (ddbVar3 != null) {
                    ddbVar3.D0 = fg7.s1(i2).l5();
                    vgbVar.W1 = !vgbVar.L1.c;
                    vgbVar.g(null);
                    vgbVar.j();
                    vgbVar.k();
                    vgbVar.x();
                    ddb ddbVar4 = vgbVar.L1;
                    ddbVar4.i(true);
                    ddbVar4.C0 = vgbVar.d1.getText();
                    vgbVar.L1 = null;
                    vgbVar.W(ddbVar4, true);
                    hs3 hs3Var = fg7.s1(i2).O1().w;
                    if (ddbVar4.c) {
                        hs3Var.d(ddbVar4);
                    } else {
                        ArrayList arrayList = hs3Var.b;
                        if (!ddbVar4.u) {
                            hs3Var.e(ddbVar4);
                            ddbVar4.b = Utilities.b.nextLong();
                            gs3 gs3Var = new gs3(ddbVar4);
                            arrayList.remove(ddbVar4);
                            arrayList.add(0, ddbVar4);
                            hs3Var.a(gs3Var);
                        }
                    }
                    vgbVar.J(0, true);
                    return;
                }
                return;
        }
    }
}
