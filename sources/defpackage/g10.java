package defpackage;

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
public final class g10 implements ud6, vd, ixb, jxb, vm0, xx7 {
    public final byte a;

    public g10(byte b) {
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
                qc3 qc3Var = (qc3) obj;
                sc3 sc3Var = qc3Var.a;
                if (qc3Var == sc3Var.j && sc3Var.n != null) {
                    mj2 mj2Var = sc3Var.p;
                    int i = mj2Var.b;
                    if (i != -1) {
                        long j2 = ((a20) mj2Var.e).f / i;
                        s50 s50Var = sc3Var.t;
                        s50Var.getClass();
                        j = wkc.Z(s50Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    sc3Var.n.J0(wkc.i0(j), ((a20) sc3Var.p.e).f, SystemClock.elapsedRealtime() - sc3Var.Z);
                    return;
                }
                return;
            case 3:
                c50 c50Var2 = ((qc3) obj).a.n;
                if (c50Var2 != null) {
                    c50Var2.y(new dl5((byte) 14));
                    return;
                }
                return;
            case 4:
                qc3 qc3Var2 = (qc3) obj;
                sc3 sc3Var2 = qc3Var2.a;
                if (qc3Var2 == sc3Var2.j && (c50Var = sc3Var2.n) != null && sc3Var2.R) {
                    c50Var.C0();
                    return;
                }
                return;
            case 5:
                qc3 qc3Var3 = (qc3) obj;
                sc3 sc3Var3 = qc3Var3.a;
                if (qc3Var3 == sc3Var3.j && sc3Var3.P) {
                    sc3Var3.Q = true;
                    return;
                }
                return;
            default:
                c50 c50Var3 = ((pc3) obj).a.n;
                if (c50Var3 != null) {
                    c50Var3.f0();
                    return;
                }
                return;
        }
    }

    @Override
    public final int l(iwb iwbVar, boolean z) {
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
                if (be6.e(262144)) {
                    f = 0.82f;
                } else {
                    f = 0.76f;
                }
                int w0 = nwb.w0(nwb.d6, iwbVar);
                if (z) {
                    return nwb.r1(0.9f, -15658735);
                }
                return v2e.m(f, w0, -14145496);
            case 11:
                if (be6.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return nwb.r1(f2, nwb.w0(nwb.d6, iwbVar));
            case 12:
                if (!be6.e(256)) {
                    return nwb.x0(null, nwb.G8, false);
                }
                int x0 = nwb.x0(null, nwb.G8, false);
                if (z) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.825f;
                }
                return nwb.r1(f3, x0);
            case 13:
                if (be6.e(262144)) {
                    f4 = 0.85f;
                } else {
                    f4 = 0.76f;
                }
                return v2e.m(f4, nwb.w0(nwb.d6, iwbVar), nwb.w0(nwb.Je, iwbVar));
            case 14:
                if (be6.e(262144)) {
                    f5 = 0.85f;
                } else {
                    f5 = 0.8f;
                }
                return v2e.m(f5, nwb.w0(nwb.a7, iwbVar), nwb.w0(nwb.d6, iwbVar));
            case 15:
                if (be6.e(262144)) {
                    f6 = 0.85f;
                } else {
                    f6 = 0.76f;
                }
                return v2e.m(f6, nwb.w0(nwb.d6, iwbVar), nwb.w0(nwb.Ol, iwbVar));
            case 16:
                if (be6.e(262144)) {
                    f7 = 0.85f;
                } else {
                    f7 = 0.76f;
                }
                return v2e.m(f7, nwb.w0(nwb.d6, iwbVar), nwb.w0(nwb.Ol, iwbVar));
            case 17:
                return 855638016;
            case 18:
                return 1073741824;
            case 19:
                return nwb.r1(0.88f, nwb.w0(nwb.d6, iwbVar));
            case 20:
                if (be6.e(262144)) {
                    f8 = 0.85f;
                } else {
                    f8 = 0.76f;
                }
                return nwb.r1(f8, nwb.w0(nwb.uj, iwbVar));
            case 21:
                int w02 = nwb.w0(nwb.h5, iwbVar);
                if (z) {
                    f9 = 0.82f;
                } else {
                    f9 = 0.78f;
                }
                return nwb.r1(f9, w02);
            case 22:
                return nwb.r1(0.075f, -16777216);
            case 23:
                int w03 = nwb.w0(nwb.G8, iwbVar);
                if (z) {
                    f10 = 0.85f;
                } else {
                    f10 = 0.825f;
                }
                return nwb.r1(f10, w03);
            case 24:
                if (be6.e(262144)) {
                    f11 = 0.85f;
                } else {
                    f11 = 0.76f;
                }
                return v2e.m(f11, nwb.w0(nwb.d6, iwbVar), nwb.w0(nwb.Nl, iwbVar));
            case 25:
                if (be6.e(262144)) {
                    f12 = 0.85f;
                } else {
                    f12 = 0.76f;
                }
                return nwb.r1(f12, nwb.w0(nwb.d6, iwbVar));
            case 26:
                return nwb.r1(0.78f, nwb.w0(nwb.h5, iwbVar));
            case 27:
                return nwb.r1(0.7f, nwb.w0(nwb.d6, iwbVar));
            default:
                be6.e(262144);
                return 0;
        }
    }

    @Override
    public final void m(de deVar, int i) {
        deVar.dismiss();
    }
}
