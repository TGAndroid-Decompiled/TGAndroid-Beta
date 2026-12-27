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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class aub implements CameraView.CameraViewDelegate, ve, nje, srb, s78, zaf, ysb {
    public final byte a;
    public final lvb b;

    public aub(lvb lvbVar, byte b) {
        this.a = b;
        this.b = lvbVar;
    }

    @Override
    public final w9f D1(View view, w9f w9fVar) {
        t26 J0 = an.J0(w9fVar, false);
        int i = J0.a;
        lvb lvbVar = this.b;
        lvbVar.c0 = i;
        lvbVar.d0 = J0.b;
        lvbVar.e0 = J0.c;
        lvbVar.f0 = J0.d;
        lvbVar.n.requestLayout();
        return w9f.b;
    }

    @Override
    public final void a(do4 do4Var) {
        urb urbVar;
        v17 v17Var;
        if (do4Var != null && (urbVar = this.b.O1) != null && (v17Var = urbVar.a1) != null) {
            do4Var.c(new hk3(v17Var, (byte) 6));
        }
    }

    @Override
    public final void b(float f) {
        lvb lvbVar = this.b;
        rub rubVar = lvbVar.F0;
        if (rubVar != null) {
            lvbVar.X1 = f;
            rubVar.setZoom(f);
        }
        lvbVar.j0(true);
    }

    @Override
    public final void c(final ntb ntbVar, final boolean z, final boolean z2, boolean z3, final boolean z4, final TLRPC.InputPeer inputPeer, final int i, lpb lpbVar, final tcb tcbVar) {
        int i2 = 0;
        switch (this.a) {
            case 11:
                ArrayList arrayList = ntbVar.b;
                lvb lvbVar = this.b;
                if (lvbVar.O1 != null) {
                    lvbVar.b1.x(5, true);
                    lvbVar.O1.E0 = ntbVar;
                    int i3 = lvbVar.c;
                    int i4 = rtb.a;
                    SerializedData serializedData = new SerializedData(true);
                    rtb.c(serializedData, ntbVar);
                    SerializedData serializedData2 = new SerializedData(serializedData.length());
                    serializedData.cleanup();
                    rtb.c(serializedData2, ntbVar);
                    kq7.w1(i3).d4.edit().putString("story_privacy2", Utilities.f(serializedData2.toByteArray())).apply();
                    serializedData2.cleanup();
                    urb urbVar = lvbVar.O1;
                    urbVar.G0 = z3;
                    urbVar.H0 = z2;
                    urbVar.F0.clear();
                    lvbVar.O1.F0.addAll(arrayList);
                    urb urbVar2 = lvbVar.O1;
                    urbVar2.l = true;
                    urbVar2.v0 = inputPeer;
                    ArrayList arrayList2 = lvbVar.L1;
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        while (i2 < size) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            urb urbVar3 = (urb) obj;
                            urbVar3.E0 = ntbVar;
                            ArrayList arrayList3 = urbVar3.F0;
                            urbVar3.G0 = z3;
                            urbVar3.H0 = z2;
                            arrayList3.clear();
                            arrayList3.addAll(arrayList);
                            urbVar3.l = true;
                            urbVar3.v0 = inputPeer;
                        }
                    }
                    lvbVar.g(new lpb(lvbVar, lpbVar, (byte) 21));
                    return;
                }
                return;
            default:
                String[] strArr = z4 ? new String[0] : new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
                final lvb lvbVar2 = this.b;
                o3h.b(strArr, strArr, new qhe() {
                    @Override
                    public final void a(Object obj2) {
                        boolean z5;
                        final boolean z6;
                        TLRPC.InputPeer inputPeer2;
                        long e;
                        final lvb lvbVar3 = lvb.this;
                        int i5 = lvbVar3.c;
                        boolean booleanValue = ((Boolean) obj2).booleanValue();
                        final tcb tcbVar2 = tcbVar;
                        if (!booleanValue) {
                            tcbVar2.run();
                            return;
                        }
                        rub rubVar = lvbVar3.F0;
                        if (rubVar != null && !rubVar.isFrontface()) {
                            z6 = false;
                            z5 = true;
                        } else {
                            z5 = true;
                            z6 = true;
                        }
                        final ?? tLMethod = new TLMethod();
                        tLMethod.privacy_rules = new ArrayList<>();
                        tLMethod.noforwards = z2 ^ z5;
                        TLRPC.InputPeer inputPeer3 = inputPeer;
                        if (inputPeer3 == null) {
                            inputPeer2 = new TLRPC.TL_inputPeerSelf();
                        } else {
                            inputPeer2 = inputPeer3;
                        }
                        tLMethod.peer = inputPeer2;
                        if (inputPeer3 != null && !(inputPeer3 instanceof TLRPC.TL_inputPeerSelf)) {
                            e = dm3.m(inputPeer3);
                        } else {
                            e = mfe.h(i5).e();
                        }
                        final long j = e;
                        tLMethod.privacy_rules.addAll(ntbVar.b);
                        tLMethod.random_id = Utilities.b.nextLong();
                        final boolean z7 = z4;
                        tLMethod.rtmp_stream = z7;
                        tLMethod.messages_enabled = Boolean.valueOf(z);
                        tLMethod.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(i5).sendRequest(tLMethod, new RequestDelegate() {
                            @Override
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                an.h3(new ufb(lvb.this, tLObject, tLMethod, z7, j, z6, tL_error, tcbVar2));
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
    public final void o(df dfVar, int i) {
        byte b = this.a;
        urb urbVar = null;
        lvb lvbVar = this.b;
        switch (b) {
            case 1:
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    lvbVar.b.startActivity(intent);
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 2:
            case 4:
            case 7:
            case 8:
            default:
                urb urbVar2 = lvbVar.O1;
                if (urbVar2 != null && !urbVar2.g && ((!urbVar2.n || urbVar2.u) && urbVar2.c)) {
                    kq7.w1(lvbVar.c).S1().w.b(lvbVar.O1);
                    lvbVar.O1 = null;
                } else {
                    urbVar = urbVar2;
                }
                if (urbVar != null && (urbVar.o || urbVar.g || (urbVar.n && !urbVar.u))) {
                    lvbVar.p(true);
                    return;
                } else {
                    lvbVar.J(0, true);
                    return;
                }
            case 3:
                try {
                    Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                    lvbVar.b.startActivity(intent2);
                    return;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
            case 5:
                try {
                    Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                    lvbVar.b.startActivity(intent3);
                    return;
                } catch (Exception e3) {
                    mk4.g(e3, true);
                    return;
                }
            case 6:
                try {
                    Intent intent4 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent4.setData(Uri.parse("package:" + a.b.getPackageName()));
                    lvbVar.b.startActivity(intent4);
                    return;
                } catch (Exception e4) {
                    mk4.g(e4, true);
                    return;
                }
            case 9:
                int i2 = lvbVar.c;
                urb urbVar3 = lvbVar.O1;
                if (urbVar3 != null) {
                    urbVar3.D0 = kq7.w1(i2).s5();
                    lvbVar.Z1 = !lvbVar.O1.c;
                    lvbVar.g(null);
                    lvbVar.j();
                    lvbVar.k();
                    lvbVar.x();
                    urb urbVar4 = lvbVar.O1;
                    urbVar4.i(true);
                    urbVar4.C0 = lvbVar.g1.getText();
                    lvbVar.O1 = null;
                    lvbVar.W(urbVar4, true);
                    rx3 rx3Var = kq7.w1(i2).S1().w;
                    if (urbVar4.c) {
                        rx3Var.d(urbVar4);
                    } else {
                        ArrayList arrayList = rx3Var.b;
                        if (!urbVar4.u) {
                            rx3Var.e(urbVar4);
                            urbVar4.b = Utilities.b.nextLong();
                            qx3 qx3Var = new qx3(urbVar4);
                            arrayList.remove(urbVar4);
                            arrayList.add(0, urbVar4);
                            rx3Var.a(qx3Var);
                        }
                    }
                    lvbVar.J(0, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onCameraInit() {
        lvb lvbVar = this.b;
        String B = lvbVar.B();
        String str = null;
        if (TextUtils.equals(B, lvbVar.E())) {
            B = null;
        }
        if (lvbVar.j0 == 0) {
            str = B;
        }
        lvbVar.e0(str);
        abf abfVar = lvbVar.Z0;
        if (abfVar != null) {
            lvbVar.X1 = 0.0f;
            abfVar.b(false, 0.0f);
        }
        lvbVar.m0(true);
    }
}
