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
public final class ikb implements CameraView.CameraViewDelegate, re, tdf, dib, t18, d5g, gjb {
    public final byte a;
    public final rlb b;

    public ikb(rlb rlbVar, byte b) {
        this.a = b;
        this.b = rlbVar;
    }

    @Override
    public final void a(mk4 mk4Var) {
        fib fibVar;
        dw6 dw6Var;
        if (mk4Var != null && (fibVar = this.b.O1) != null && (dw6Var = fibVar.a1) != null) {
            mk4Var.c(new nk4(dw6Var));
        }
    }

    @Override
    public final void b(float f) {
        rlb rlbVar = this.b;
        xkb xkbVar = rlbVar.F0;
        if (xkbVar != null) {
            rlbVar.X1 = f;
            xkbVar.setZoom(f);
        }
        rlbVar.j0(true);
    }

    @Override
    public final void c(final vjb vjbVar, final boolean z, final boolean z2, boolean z3, final boolean z4, final g8c g8cVar, final int i, ufb ufbVar, final vib vibVar) {
        int i2 = 0;
        switch (this.a) {
            case 11:
                ArrayList arrayList = vjbVar.b;
                rlb rlbVar = this.b;
                if (rlbVar.O1 != null) {
                    rlbVar.b1.x(5, true);
                    rlbVar.O1.E0 = vjbVar;
                    int i3 = rlbVar.c;
                    int i4 = gb1.b;
                    SerializedData serializedData = new SerializedData(true);
                    gb1.c(serializedData, vjbVar);
                    SerializedData serializedData2 = new SerializedData(serializedData.length());
                    serializedData.cleanup();
                    gb1.c(serializedData2, vjbVar);
                    mk7.w1(i3).d4.edit().putString("story_privacy2", Utilities.f(serializedData2.toByteArray())).apply();
                    serializedData2.cleanup();
                    fib fibVar = rlbVar.O1;
                    fibVar.G0 = z3;
                    fibVar.H0 = z2;
                    fibVar.F0.clear();
                    rlbVar.O1.F0.addAll(arrayList);
                    fib fibVar2 = rlbVar.O1;
                    fibVar2.l = true;
                    fibVar2.v0 = g8cVar;
                    ArrayList arrayList2 = rlbVar.L1;
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        while (i2 < size) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            fib fibVar3 = (fib) obj;
                            fibVar3.E0 = vjbVar;
                            ArrayList arrayList3 = fibVar3.F0;
                            fibVar3.G0 = z3;
                            fibVar3.H0 = z2;
                            arrayList3.clear();
                            arrayList3.addAll(arrayList);
                            fibVar3.l = true;
                            fibVar3.v0 = g8cVar;
                        }
                    }
                    rlbVar.g(new ufb(rlbVar, ufbVar, (byte) 23));
                    return;
                }
                return;
            default:
                String[] strArr = z4 ? new String[0] : new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
                final rlb rlbVar2 = this.b;
                gyh.b(strArr, strArr, new ubf() {
                    @Override
                    public final void a(Object obj2) {
                        boolean z5;
                        final boolean z6;
                        g8c g8cVar2;
                        long e;
                        final rlb rlbVar3 = rlb.this;
                        int i5 = rlbVar3.c;
                        boolean booleanValue = ((Boolean) obj2).booleanValue();
                        final vib vibVar2 = vibVar;
                        if (!booleanValue) {
                            vibVar2.run();
                            return;
                        }
                        xkb xkbVar = rlbVar3.F0;
                        if (xkbVar != null && !xkbVar.isFrontface()) {
                            z6 = false;
                            z5 = true;
                        } else {
                            z5 = true;
                            z6 = true;
                        }
                        final ?? tLMethod = new TLMethod();
                        tLMethod.privacy_rules = new ArrayList<>();
                        tLMethod.noforwards = z2 ^ z5;
                        g8c g8cVar3 = g8cVar;
                        if (g8cVar3 == null) {
                            g8cVar2 = new TLObject();
                        } else {
                            g8cVar2 = g8cVar3;
                        }
                        tLMethod.peer = g8cVar2;
                        if (g8cVar3 != null && !(g8cVar3 instanceof p8c)) {
                            e = gj3.m(g8cVar3);
                        } else {
                            e = t9f.h(i5).e();
                        }
                        final long j = e;
                        tLMethod.privacy_rules.addAll(vjbVar.b);
                        tLMethod.random_id = Utilities.b.nextLong();
                        final boolean z7 = z4;
                        tLMethod.rtmp_stream = z7;
                        tLMethod.messages_enabled = Boolean.valueOf(z);
                        tLMethod.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(i5).sendRequest(tLMethod, new RequestDelegate() {
                            @Override
                            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                                nm.h3(new k6b(rlb.this, tLObject, tLMethod, z7, j, z6, tL_error, vibVar2));
                            }
                        });
                    }
                });
                return;
        }
    }

    @Override
    public final Bitmap k(BitmapFactory.Options options) {
        return BitmapFactory.decodeFile(this.b.O1.L.getAbsolutePath(), options);
    }

    @Override
    public final void onCameraInit() {
        rlb rlbVar = this.b;
        String B = rlbVar.B();
        String str = null;
        if (TextUtils.equals(B, rlbVar.E())) {
            B = null;
        }
        if (rlbVar.j0 == 0) {
            str = B;
        }
        rlbVar.e0(str);
        e5g e5gVar = rlbVar.Z0;
        if (e5gVar != null) {
            rlbVar.X1 = 0.0f;
            e5gVar.b(false, 0.0f);
        }
        rlbVar.m0(true);
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        fib fibVar = null;
        rlb rlbVar = this.b;
        switch (b) {
            case 1:
                rlbVar.getClass();
                try {
                    Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent.setData(Uri.parse("package:" + a.b.getPackageName()));
                    rlbVar.b.startActivity(intent);
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 2:
            case 4:
            case 7:
            case 8:
            default:
                fib fibVar2 = rlbVar.O1;
                if (fibVar2 != null && !fibVar2.g && ((!fibVar2.n || fibVar2.u) && fibVar2.c)) {
                    mk7.w1(rlbVar.c).S1().w.b(rlbVar.O1);
                    rlbVar.O1 = null;
                } else {
                    fibVar = fibVar2;
                }
                if (fibVar != null && (fibVar.o || fibVar.g || (fibVar.n && !fibVar.u))) {
                    rlbVar.p(true);
                    return;
                } else {
                    rlbVar.J(0, true);
                    return;
                }
            case 3:
                rlbVar.getClass();
                try {
                    Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent2.setData(Uri.parse("package:" + a.b.getPackageName()));
                    rlbVar.b.startActivity(intent2);
                    return;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
            case 5:
                try {
                    Intent intent3 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent3.setData(Uri.parse("package:" + a.b.getPackageName()));
                    rlbVar.b.startActivity(intent3);
                    return;
                } catch (Exception e3) {
                    ug4.g(e3, true);
                    return;
                }
            case 6:
                rlbVar.getClass();
                try {
                    Intent intent4 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent4.setData(Uri.parse("package:" + a.b.getPackageName()));
                    rlbVar.b.startActivity(intent4);
                    return;
                } catch (Exception e4) {
                    ug4.g(e4, true);
                    return;
                }
            case 9:
                int i2 = rlbVar.c;
                fib fibVar3 = rlbVar.O1;
                if (fibVar3 != null) {
                    fibVar3.D0 = mk7.w1(i2).q5();
                    rlbVar.Z1 = !rlbVar.O1.c;
                    rlbVar.g(null);
                    rlbVar.j();
                    rlbVar.k();
                    rlbVar.x();
                    fib fibVar4 = rlbVar.O1;
                    fibVar4.i(true);
                    fibVar4.C0 = rlbVar.g1.getText();
                    rlbVar.O1 = null;
                    rlbVar.W(fibVar4, true);
                    qu3 qu3Var = mk7.w1(i2).S1().w;
                    if (fibVar4.c) {
                        qu3Var.d(fibVar4);
                    } else {
                        ArrayList arrayList = qu3Var.b;
                        if (!fibVar4.u) {
                            qu3Var.e(fibVar4);
                            fibVar4.b = Utilities.b.nextLong();
                            pu3 pu3Var = new pu3(fibVar4);
                            arrayList.remove(fibVar4);
                            arrayList.add(0, fibVar4);
                            qu3Var.a(pu3Var);
                        }
                    }
                    rlbVar.J(0, true);
                    return;
                }
                return;
        }
    }

    @Override
    public final b4g w1(View view, b4g b4gVar) {
        ex5 J0 = nm.J0(b4gVar, false);
        int i = J0.a;
        rlb rlbVar = this.b;
        rlbVar.c0 = i;
        rlbVar.d0 = J0.b;
        rlbVar.e0 = J0.c;
        rlbVar.f0 = J0.d;
        rlbVar.n.requestLayout();
        return b4g.b;
    }
}
