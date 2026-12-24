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
public final class iub implements CameraView.CameraViewDelegate, we, i0d, zrb, x78, trd, ftb {
    public final byte a;
    public final svb b;

    public iub(svb svbVar, byte b) {
        this.a = b;
        this.b = svbVar;
    }

    @Override
    public final rqd A1(View view, rqd rqdVar) {
        b36 J0 = cn.J0(rqdVar, false);
        int i = J0.a;
        svb svbVar = this.b;
        svbVar.c0 = i;
        svbVar.d0 = J0.b;
        svbVar.e0 = J0.c;
        svbVar.f0 = J0.d;
        svbVar.n.requestLayout();
        return rqd.b;
    }

    @Override
    public final void a(ko4 ko4Var) {
        bsb bsbVar;
        c27 c27Var;
        if (ko4Var != null && (bsbVar = this.b.O1) != null && (c27Var = bsbVar.a1) != null) {
            ko4Var.c(new lo4(c27Var, (byte) 0));
        }
    }

    @Override
    public final void b(float f) {
        svb svbVar = this.b;
        yub yubVar = svbVar.F0;
        if (yubVar != null) {
            svbVar.X1 = f;
            yubVar.setZoom(f);
        }
        svbVar.j0(true);
    }

    @Override
    public final void c(final utb utbVar, final boolean z, final boolean z2, boolean z3, final boolean z4, final TLRPC.InputPeer inputPeer, final int i, rpb rpbVar, final adb adbVar) {
        int i2 = 0;
        switch (this.a) {
            case 11:
                ArrayList arrayList = utbVar.b;
                svb svbVar = this.b;
                if (svbVar.O1 != null) {
                    svbVar.b1.x(5, true);
                    svbVar.O1.E0 = utbVar;
                    int i3 = svbVar.c;
                    int i4 = ytb.a;
                    SerializedData serializedData = new SerializedData(true);
                    ytb.c(serializedData, utbVar);
                    SerializedData serializedData2 = new SerializedData(serializedData.length());
                    serializedData.cleanup();
                    ytb.c(serializedData2, utbVar);
                    pq7.v1(i3).d4.edit().putString("story_privacy2", Utilities.f(serializedData2.toByteArray())).apply();
                    serializedData2.cleanup();
                    bsb bsbVar = svbVar.O1;
                    bsbVar.G0 = z3;
                    bsbVar.H0 = z2;
                    bsbVar.F0.clear();
                    svbVar.O1.F0.addAll(arrayList);
                    bsb bsbVar2 = svbVar.O1;
                    bsbVar2.l = true;
                    bsbVar2.v0 = inputPeer;
                    ArrayList arrayList2 = svbVar.L1;
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        while (i2 < size) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            bsb bsbVar3 = (bsb) obj;
                            bsbVar3.E0 = utbVar;
                            ArrayList arrayList3 = bsbVar3.F0;
                            bsbVar3.G0 = z3;
                            bsbVar3.H0 = z2;
                            arrayList3.clear();
                            arrayList3.addAll(arrayList);
                            bsbVar3.l = true;
                            bsbVar3.v0 = inputPeer;
                        }
                    }
                    svbVar.g(new rpb(svbVar, rpbVar, (byte) 23));
                    return;
                }
                return;
            default:
                String[] strArr = z4 ? new String[0] : new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
                final svb svbVar2 = this.b;
                hkf.b(strArr, strArr, new kyc() {
                    @Override
                    public final void a(Object obj2) {
                        boolean z5;
                        final boolean z6;
                        TLRPC.InputPeer inputPeer2;
                        long e;
                        final svb svbVar3 = svb.this;
                        int i5 = svbVar3.c;
                        boolean booleanValue = ((Boolean) obj2).booleanValue();
                        final adb adbVar2 = adbVar;
                        if (!booleanValue) {
                            adbVar2.run();
                            return;
                        }
                        yub yubVar = svbVar3.F0;
                        if (yubVar != null && !yubVar.isFrontface()) {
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
                            e = km3.m(inputPeer3);
                        } else {
                            e = hwc.h(i5).e();
                        }
                        final long j = e;
                        tL_startLive.privacy_rules.addAll(utbVar.b);
                        tL_startLive.random_id = Utilities.b.nextLong();
                        final boolean z7 = z4;
                        tL_startLive.rtmp_stream = z7;
                        tL_startLive.messages_enabled = Boolean.valueOf(z);
                        tL_startLive.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(i5).sendRequest(tL_startLive, new RequestDelegate() {
                            @Override
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                cn.g3(new agb(svb.this, tLObject, tL_startLive, z7, j, z6, tL_error, adbVar2));
                            }
                        });
                    }
                });
                return;
        }
    }

    @Override
    public final Bitmap j(BitmapFactory.Options options) {
        return BitmapFactory.decodeFile(this.b.O1.L.getAbsolutePath(), options);
    }

    @Override
    public final void onCameraInit() {
        svb svbVar = this.b;
        String B = svbVar.B();
        String str = null;
        if (TextUtils.equals(B, svbVar.E())) {
            B = null;
        }
        if (svbVar.j0 == 0) {
            str = B;
        }
        svbVar.e0(str);
        urd urdVar = svbVar.Z0;
        if (urdVar != null) {
            svbVar.X1 = 0.0f;
            urdVar.b(false, 0.0f);
        }
        svbVar.m0(true);
    }

    @Override
    public final void y(ef efVar, int i) {
        byte b = this.a;
        bsb bsbVar = null;
        svb svbVar = this.b;
        switch (b) {
            case 1:
                svbVar.getClass();
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    svbVar.b.startActivity(intent);
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 2:
            case 4:
            case 7:
            case 8:
            default:
                bsb bsbVar2 = svbVar.O1;
                if (bsbVar2 != null && !bsbVar2.g && ((!bsbVar2.n || bsbVar2.u) && bsbVar2.c)) {
                    pq7.v1(svbVar.c).R1().w.b(svbVar.O1);
                    svbVar.O1 = null;
                } else {
                    bsbVar = bsbVar2;
                }
                if (bsbVar != null && (bsbVar.o || bsbVar.g || (bsbVar.n && !bsbVar.u))) {
                    svbVar.p(true);
                    return;
                } else {
                    svbVar.J(0, true);
                    return;
                }
            case 3:
                svbVar.getClass();
                try {
                    Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                    svbVar.b.startActivity(intent2);
                    return;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return;
                }
            case 5:
                try {
                    Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                    svbVar.b.startActivity(intent3);
                    return;
                } catch (Exception e3) {
                    tk4.g(e3, true);
                    return;
                }
            case 6:
                svbVar.getClass();
                try {
                    Intent intent4 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent4.setData(Uri.parse("package:" + a.b.getPackageName()));
                    svbVar.b.startActivity(intent4);
                    return;
                } catch (Exception e4) {
                    tk4.g(e4, true);
                    return;
                }
            case 9:
                int i2 = svbVar.c;
                bsb bsbVar3 = svbVar.O1;
                if (bsbVar3 != null) {
                    bsbVar3.D0 = pq7.v1(i2).q5();
                    svbVar.Z1 = !svbVar.O1.c;
                    svbVar.g(null);
                    svbVar.j();
                    svbVar.k();
                    svbVar.x();
                    bsb bsbVar4 = svbVar.O1;
                    bsbVar4.i(true);
                    bsbVar4.C0 = svbVar.g1.getText();
                    svbVar.O1 = null;
                    svbVar.W(bsbVar4, true);
                    xx3 xx3Var = pq7.v1(i2).R1().w;
                    if (bsbVar4.c) {
                        xx3Var.d(bsbVar4);
                    } else {
                        ArrayList arrayList = xx3Var.b;
                        if (!bsbVar4.u) {
                            xx3Var.e(bsbVar4);
                            bsbVar4.b = Utilities.b.nextLong();
                            wx3 wx3Var = new wx3(bsbVar4);
                            arrayList.remove(bsbVar4);
                            arrayList.add(0, bsbVar4);
                            xx3Var.a(wx3Var);
                        }
                    }
                    svbVar.J(0, true);
                    return;
                }
                return;
        }
    }
}
