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
public final class ktb implements CameraView.CameraViewDelegate, we, wyc, arb, a78, kqd, gsb {
    public final byte a;
    public final uub b;

    public ktb(uub uubVar, byte b) {
        this.a = b;
        this.b = uubVar;
    }

    @Override
    public final void a(io4 io4Var) {
        crb crbVar;
        n17 n17Var;
        if (io4Var != null && (crbVar = this.b.O1) != null && (n17Var = crbVar.a1) != null) {
            io4Var.c(new jo4(n17Var, (byte) 0));
        }
    }

    @Override
    public final void b(float f) {
        uub uubVar = this.b;
        ztb ztbVar = uubVar.F0;
        if (ztbVar != null) {
            uubVar.X1 = f;
            ztbVar.setZoom(f);
        }
        uubVar.j0(true);
    }

    @Override
    public final void c(final wsb wsbVar, final boolean z, final boolean z2, boolean z3, final boolean z4, final TLRPC.InputPeer inputPeer, final int i, epb epbVar, final gab gabVar) {
        int i2 = 0;
        switch (this.a) {
            case 11:
                ArrayList arrayList = wsbVar.b;
                uub uubVar = this.b;
                if (uubVar.O1 != null) {
                    uubVar.b1.x(5, true);
                    uubVar.O1.E0 = wsbVar;
                    int i3 = uubVar.c;
                    int i4 = atb.a;
                    SerializedData serializedData = new SerializedData(true);
                    atb.c(serializedData, wsbVar);
                    SerializedData serializedData2 = new SerializedData(serializedData.length());
                    serializedData.cleanup();
                    atb.c(serializedData2, wsbVar);
                    cq7.w1(i3).d4.edit().putString("story_privacy2", Utilities.f(serializedData2.toByteArray())).apply();
                    serializedData2.cleanup();
                    crb crbVar = uubVar.O1;
                    crbVar.G0 = z3;
                    crbVar.H0 = z2;
                    crbVar.F0.clear();
                    uubVar.O1.F0.addAll(arrayList);
                    crb crbVar2 = uubVar.O1;
                    crbVar2.l = true;
                    crbVar2.v0 = inputPeer;
                    ArrayList arrayList2 = uubVar.L1;
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        while (i2 < size) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            crb crbVar3 = (crb) obj;
                            crbVar3.E0 = wsbVar;
                            ArrayList arrayList3 = crbVar3.F0;
                            crbVar3.G0 = z3;
                            crbVar3.H0 = z2;
                            arrayList3.clear();
                            arrayList3.addAll(arrayList);
                            crbVar3.l = true;
                            crbVar3.v0 = inputPeer;
                        }
                    }
                    uubVar.g(new epb(uubVar, epbVar, (byte) 19));
                    return;
                }
                return;
            default:
                String[] strArr = z4 ? new String[0] : new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
                final uub uubVar2 = this.b;
                zif.b(strArr, strArr, new cxc() {
                    @Override
                    public final void a(Object obj2) {
                        boolean z5;
                        final boolean z6;
                        TLRPC.InputPeer inputPeer2;
                        long e;
                        final uub uubVar3 = uub.this;
                        int i5 = uubVar3.c;
                        boolean booleanValue = ((Boolean) obj2).booleanValue();
                        final gab gabVar2 = gabVar;
                        if (!booleanValue) {
                            gabVar2.run();
                            return;
                        }
                        ztb ztbVar = uubVar3.F0;
                        if (ztbVar != null && !ztbVar.isFrontface()) {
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
                            e = im3.m(inputPeer3);
                        } else {
                            e = yuc.h(i5).e();
                        }
                        final long j = e;
                        tL_startLive.privacy_rules.addAll(wsbVar.b);
                        tL_startLive.random_id = Utilities.b.nextLong();
                        final boolean z7 = z4;
                        tL_startLive.rtmp_stream = z7;
                        tL_startLive.messages_enabled = Boolean.valueOf(z);
                        tL_startLive.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(i5).sendRequest(tL_startLive, new RequestDelegate() {
                            @Override
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                cn.g3(new bfb(uub.this, tLObject, tL_startLive, z7, j, z6, tL_error, gabVar2));
                            }
                        });
                    }
                });
                return;
        }
    }

    @Override
    public final Bitmap i(BitmapFactory.Options options) {
        return BitmapFactory.decodeFile(this.b.O1.L.getAbsolutePath(), options);
    }

    @Override
    public final void onCameraInit() {
        uub uubVar = this.b;
        String B = uubVar.B();
        String str = null;
        if (TextUtils.equals(B, uubVar.E())) {
            B = null;
        }
        if (uubVar.j0 == 0) {
            str = B;
        }
        uubVar.e0(str);
        lqd lqdVar = uubVar.Z0;
        if (lqdVar != null) {
            uubVar.X1 = 0.0f;
            lqdVar.b(false, 0.0f);
        }
        uubVar.m0(true);
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        crb crbVar = null;
        uub uubVar = this.b;
        switch (b) {
            case 1:
                uubVar.getClass();
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    uubVar.b.startActivity(intent);
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 2:
            case 4:
            case 7:
            case 8:
            default:
                crb crbVar2 = uubVar.O1;
                if (crbVar2 != null && !crbVar2.g && ((!crbVar2.n || crbVar2.u) && crbVar2.c)) {
                    cq7.w1(uubVar.c).S1().w.b(uubVar.O1);
                    uubVar.O1 = null;
                } else {
                    crbVar = crbVar2;
                }
                if (crbVar != null && (crbVar.o || crbVar.g || (crbVar.n && !crbVar.u))) {
                    uubVar.p(true);
                    return;
                } else {
                    uubVar.J(0, true);
                    return;
                }
            case 3:
                uubVar.getClass();
                try {
                    Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                    uubVar.b.startActivity(intent2);
                    return;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                    return;
                }
            case 5:
                try {
                    Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                    uubVar.b.startActivity(intent3);
                    return;
                } catch (Exception e3) {
                    rk4.g(e3, true);
                    return;
                }
            case 6:
                uubVar.getClass();
                try {
                    Intent intent4 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent4.setData(Uri.parse("package:" + a.b.getPackageName()));
                    uubVar.b.startActivity(intent4);
                    return;
                } catch (Exception e4) {
                    rk4.g(e4, true);
                    return;
                }
            case 9:
                int i2 = uubVar.c;
                crb crbVar3 = uubVar.O1;
                if (crbVar3 != null) {
                    crbVar3.D0 = cq7.w1(i2).r5();
                    uubVar.Z1 = !uubVar.O1.c;
                    uubVar.g(null);
                    uubVar.j();
                    uubVar.k();
                    uubVar.x();
                    crb crbVar4 = uubVar.O1;
                    crbVar4.i(true);
                    crbVar4.C0 = uubVar.g1.getText();
                    uubVar.O1 = null;
                    uubVar.W(crbVar4, true);
                    vx3 vx3Var = cq7.w1(i2).S1().w;
                    if (crbVar4.c) {
                        vx3Var.d(crbVar4);
                    } else {
                        ArrayList arrayList = vx3Var.b;
                        if (!crbVar4.u) {
                            vx3Var.e(crbVar4);
                            crbVar4.b = Utilities.b.nextLong();
                            ux3 ux3Var = new ux3(crbVar4);
                            arrayList.remove(crbVar4);
                            arrayList.add(0, crbVar4);
                            vx3Var.a(ux3Var);
                        }
                    }
                    uubVar.J(0, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final ipd z1(View view, ipd ipdVar) {
        x26 J0 = cn.J0(ipdVar, false);
        int i = J0.a;
        uub uubVar = this.b;
        uubVar.c0 = i;
        uubVar.d0 = J0.b;
        uubVar.e0 = J0.c;
        uubVar.f0 = J0.d;
        uubVar.n.requestLayout();
        return ipd.b;
    }
}
