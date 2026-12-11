package defpackage;

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
public final class f10 implements td6, ud, exb, fxb, wm0, kx7 {
    public final byte a;

    public f10(byte b) {
        this.a = b;
    }

    public static AudioDescriptor a(Object obj) {
        return (AudioDescriptor) obj;
    }

    @Override
    public final void c(int i, View view) {
        ((c8) view).d(i, i);
    }

    @Override
    public final String d(int i) {
        return String.valueOf(i);
    }

    @Override
    public final int e(View view) {
        c8 c8Var = (c8) view;
        if (c8Var.getTextView() != null) {
            return c8Var.getTextView().getCurrentTextColor();
        }
        return 0;
    }

    @Override
    public final void invoke(Object obj) {
        long j;
        c50 c50Var;
        switch (this.a) {
            case 2:
                oc3 oc3Var = (oc3) obj;
                qc3 qc3Var = oc3Var.a;
                if (oc3Var == qc3Var.j && qc3Var.n != null) {
                    mj2 mj2Var = qc3Var.p;
                    int i = mj2Var.b;
                    if (i != -1) {
                        long j2 = ((z10) mj2Var.e).f / i;
                        s50 s50Var = qc3Var.t;
                        s50Var.getClass();
                        j = nkc.Z(s50Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    qc3Var.n.J0(nkc.i0(j), ((z10) qc3Var.p.e).f, SystemClock.elapsedRealtime() - qc3Var.Z);
                    return;
                }
                return;
            case 3:
                c50 c50Var2 = ((oc3) obj).a.n;
                if (c50Var2 != null) {
                    c50Var2.x(new cl5((byte) 14));
                    return;
                }
                return;
            case 4:
                oc3 oc3Var2 = (oc3) obj;
                qc3 qc3Var2 = oc3Var2.a;
                if (oc3Var2 == qc3Var2.j && (c50Var = qc3Var2.n) != null && qc3Var2.R) {
                    c50Var.C0();
                    return;
                }
                return;
            case 5:
                oc3 oc3Var3 = (oc3) obj;
                qc3 qc3Var3 = oc3Var3.a;
                if (oc3Var3 == qc3Var3.j && qc3Var3.P) {
                    qc3Var3.Q = true;
                    return;
                }
                return;
            default:
                c50 c50Var3 = ((nc3) obj).a.n;
                if (c50Var3 != null) {
                    c50Var3.c0();
                    return;
                }
                return;
        }
    }

    @Override
    public final int m(ewb ewbVar, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        switch (this.a) {
            case 10:
                if (ae6.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.8f;
                }
                return o2e.m(f, jwb.w0(jwb.a7, ewbVar), jwb.w0(jwb.d6, ewbVar));
            case 11:
                ae6.e(262144);
                return 0;
            case 12:
                if (ae6.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return jwb.r1(f2, jwb.w0(jwb.d6, ewbVar));
            case 13:
                if (!ae6.e(256)) {
                    return jwb.x0(null, jwb.G8, false);
                }
                int x0 = jwb.x0(null, jwb.G8, false);
                if (z) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.825f;
                }
                return jwb.r1(f3, x0);
            case 14:
                if (ae6.e(262144)) {
                    f4 = 0.85f;
                } else {
                    f4 = 0.76f;
                }
                return o2e.m(f4, jwb.w0(jwb.d6, ewbVar), jwb.w0(jwb.Je, ewbVar));
            case 15:
                if (ae6.e(262144)) {
                    f5 = 0.85f;
                } else {
                    f5 = 0.76f;
                }
                return o2e.m(f5, jwb.w0(jwb.d6, ewbVar), jwb.w0(jwb.Ol, ewbVar));
            case 16:
                if (ae6.e(262144)) {
                    f6 = 0.85f;
                } else {
                    f6 = 0.76f;
                }
                return o2e.m(f6, jwb.w0(jwb.d6, ewbVar), jwb.w0(jwb.Ol, ewbVar));
            case 17:
                return 855638016;
            case 18:
                return 1073741824;
            case 19:
                return jwb.r1(0.88f, jwb.w0(jwb.d6, ewbVar));
            case 20:
                if (ae6.e(262144)) {
                    f7 = 0.82f;
                } else {
                    f7 = 0.76f;
                }
                int w0 = jwb.w0(jwb.d6, ewbVar);
                if (z) {
                    return jwb.r1(0.9f, -15658735);
                }
                return o2e.m(f7, w0, -14145496);
            case 21:
                int w02 = jwb.w0(jwb.h5, ewbVar);
                if (z) {
                    f8 = 0.82f;
                } else {
                    f8 = 0.78f;
                }
                return jwb.r1(f8, w02);
            case 22:
                return jwb.r1(0.075f, -16777216);
            case 23:
                if (ae6.e(262144)) {
                    f9 = 0.85f;
                } else {
                    f9 = 0.76f;
                }
                return jwb.r1(f9, jwb.w0(jwb.uj, ewbVar));
            case 24:
                int w03 = jwb.w0(jwb.G8, ewbVar);
                if (z) {
                    f10 = 0.85f;
                } else {
                    f10 = 0.825f;
                }
                return jwb.r1(f10, w03);
            case 25:
                if (ae6.e(262144)) {
                    f11 = 0.85f;
                } else {
                    f11 = 0.76f;
                }
                return o2e.m(f11, jwb.w0(jwb.d6, ewbVar), jwb.w0(jwb.Nl, ewbVar));
            case 26:
                if (ae6.e(262144)) {
                    f12 = 0.85f;
                } else {
                    f12 = 0.76f;
                }
                return jwb.r1(f12, jwb.w0(jwb.d6, ewbVar));
            case 27:
                return jwb.r1(0.78f, jwb.w0(jwb.h5, ewbVar));
            default:
                return jwb.r1(0.7f, jwb.w0(jwb.d6, ewbVar));
        }
    }

    @Override
    public final void p(ce ceVar, int i) {
        ceVar.dismiss();
    }
}
