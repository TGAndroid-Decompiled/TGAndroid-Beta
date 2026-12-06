package defpackage;

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
public final class b10 implements pc6, td, nwb, owb, qm0, sw7 {
    public final byte a;

    public b10(byte b) {
        this.a = b;
    }

    public static AudioDescriptor a(Object obj) {
        return (AudioDescriptor) obj;
    }

    @Override
    public final String d(int i) {
        return String.valueOf(i);
    }

    @Override
    public final void e(int i, View view) {
        ((c8) view).d(i, i);
    }

    @Override
    public final int h(View view) {
        c8 c8Var = (c8) view;
        if (c8Var.getTextView() != null) {
            return c8Var.getTextView().getCurrentTextColor();
        }
        return 0;
    }

    @Override
    public final void invoke(Object obj) {
        long j;
        x40 x40Var;
        switch (this.a) {
            case 2:
                lc3 lc3Var = (lc3) obj;
                nc3 nc3Var = lc3Var.a;
                if (lc3Var == nc3Var.j && nc3Var.n != null) {
                    ij2 ij2Var = nc3Var.p;
                    int i = ij2Var.b;
                    if (i != -1) {
                        long j2 = ((v10) ij2Var.e).f / i;
                        n50 n50Var = nc3Var.t;
                        n50Var.getClass();
                        j = dkc.Z(n50Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    nc3Var.n.J0(dkc.i0(j), ((v10) nc3Var.p.e).f, SystemClock.elapsedRealtime() - nc3Var.Z);
                    return;
                }
                return;
            case 3:
                x40 x40Var2 = ((lc3) obj).a.n;
                if (x40Var2 != null) {
                    x40Var2.w(new zj5((byte) 14));
                    return;
                }
                return;
            case 4:
                lc3 lc3Var2 = (lc3) obj;
                nc3 nc3Var2 = lc3Var2.a;
                if (lc3Var2 == nc3Var2.j && (x40Var = nc3Var2.n) != null && nc3Var2.R) {
                    x40Var.D0();
                    return;
                }
                return;
            case 5:
                lc3 lc3Var3 = (lc3) obj;
                nc3 nc3Var3 = lc3Var3.a;
                if (lc3Var3 == nc3Var3.j && nc3Var3.P) {
                    nc3Var3.Q = true;
                    return;
                }
                return;
            default:
                x40 x40Var3 = ((kc3) obj).a.n;
                if (x40Var3 != null) {
                    x40Var3.f0();
                    return;
                }
                return;
        }
    }

    @Override
    public final int l(nvb nvbVar, boolean z) {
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
                if (wc6.e(262144)) {
                    f = 0.82f;
                } else {
                    f = 0.76f;
                }
                int w0 = svb.w0(svb.d6, nvbVar);
                if (z) {
                    return svb.r1(0.9f, -15658735);
                }
                return c2e.m(f, w0, -14145496);
            case 11:
                if (wc6.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return svb.r1(f2, svb.w0(svb.d6, nvbVar));
            case 12:
                if (!wc6.e(256)) {
                    return svb.x0(null, svb.G8, false);
                }
                int x0 = svb.x0(null, svb.G8, false);
                if (z) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.825f;
                }
                return svb.r1(f3, x0);
            case 13:
                if (wc6.e(262144)) {
                    f4 = 0.85f;
                } else {
                    f4 = 0.76f;
                }
                return c2e.m(f4, svb.w0(svb.d6, nvbVar), svb.w0(svb.Je, nvbVar));
            case 14:
                if (wc6.e(262144)) {
                    f5 = 0.85f;
                } else {
                    f5 = 0.8f;
                }
                return c2e.m(f5, svb.w0(svb.a7, nvbVar), svb.w0(svb.d6, nvbVar));
            case 15:
                if (wc6.e(262144)) {
                    f6 = 0.85f;
                } else {
                    f6 = 0.76f;
                }
                return c2e.m(f6, svb.w0(svb.d6, nvbVar), svb.w0(svb.Ol, nvbVar));
            case 16:
                if (wc6.e(262144)) {
                    f7 = 0.85f;
                } else {
                    f7 = 0.76f;
                }
                return c2e.m(f7, svb.w0(svb.d6, nvbVar), svb.w0(svb.Ol, nvbVar));
            case 17:
                return 855638016;
            case 18:
                return 1073741824;
            case 19:
                return svb.r1(0.88f, svb.w0(svb.d6, nvbVar));
            case 20:
                if (wc6.e(262144)) {
                    f8 = 0.85f;
                } else {
                    f8 = 0.76f;
                }
                return svb.r1(f8, svb.w0(svb.uj, nvbVar));
            case 21:
                int w02 = svb.w0(svb.h5, nvbVar);
                if (z) {
                    f9 = 0.82f;
                } else {
                    f9 = 0.78f;
                }
                return svb.r1(f9, w02);
            case 22:
                return svb.r1(0.075f, -16777216);
            case 23:
                int w03 = svb.w0(svb.G8, nvbVar);
                if (z) {
                    f10 = 0.85f;
                } else {
                    f10 = 0.825f;
                }
                return svb.r1(f10, w03);
            case 24:
                if (wc6.e(262144)) {
                    f11 = 0.85f;
                } else {
                    f11 = 0.76f;
                }
                return c2e.m(f11, svb.w0(svb.d6, nvbVar), svb.w0(svb.Nl, nvbVar));
            case 25:
                if (wc6.e(262144)) {
                    f12 = 0.85f;
                } else {
                    f12 = 0.76f;
                }
                return svb.r1(f12, svb.w0(svb.d6, nvbVar));
            case 26:
                return svb.r1(0.78f, svb.w0(svb.h5, nvbVar));
            case 27:
                return svb.r1(0.7f, svb.w0(svb.d6, nvbVar));
            default:
                wc6.e(262144);
                return 0;
        }
    }

    @Override
    public final void r(wd wdVar, int i) {
        wdVar.dismiss();
    }
}
