package defpackage;

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
public final class sz implements vd, gf6, o1c, p1c, um0, qz7 {
    public final byte a;

    public sz(byte b) {
        this.a = b;
    }

    public static AudioDescriptor a(Object obj) {
        return (AudioDescriptor) obj;
    }

    @Override
    public final String c(int i) {
        return String.valueOf(i);
    }

    @Override
    public final void d(int i, View view) {
        ((c8) view).d(i, i);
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
        d50 d50Var;
        switch (this.a) {
            case 3:
                xc3 xc3Var = (xc3) obj;
                zc3 zc3Var = xc3Var.a;
                if (xc3Var == zc3Var.j && zc3Var.n != null) {
                    yj2 yj2Var = zc3Var.p;
                    int i = yj2Var.b;
                    if (i != -1) {
                        long j2 = ((z10) yj2Var.e).f / i;
                        t50 t50Var = zc3Var.t;
                        t50Var.getClass();
                        j = spc.Z(t50Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    zc3Var.n.X(spc.i0(j), ((z10) zc3Var.p.e).f, SystemClock.elapsedRealtime() - zc3Var.Z);
                    return;
                }
                return;
            case 4:
                d50 d50Var2 = ((xc3) obj).a.n;
                if (d50Var2 != null) {
                    d50Var2.m(new nm5((byte) 14));
                    return;
                }
                return;
            case 5:
                xc3 xc3Var2 = (xc3) obj;
                zc3 zc3Var2 = xc3Var2.a;
                if (xc3Var2 == zc3Var2.j && (d50Var = zc3Var2.n) != null && zc3Var2.R) {
                    d50Var.R();
                    return;
                }
                return;
            case 6:
                xc3 xc3Var3 = (xc3) obj;
                zc3 zc3Var3 = xc3Var3.a;
                if (xc3Var3 == zc3Var3.j && zc3Var3.P) {
                    zc3Var3.Q = true;
                    return;
                }
                return;
            default:
                d50 d50Var3 = ((wc3) obj).a.n;
                if (d50Var3 != null) {
                    d50Var3.E();
                    return;
                }
                return;
        }
    }

    @Override
    public final int m(k0c k0cVar, boolean z) {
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
        switch (this.a) {
            case 11:
                if (nf6.e(262144)) {
                    f = 0.82f;
                } else {
                    f = 0.76f;
                }
                int u0 = p0c.u0(p0c.X5, k0cVar);
                if (z) {
                    return p0c.p1(0.9f, -15658735);
                }
                return v7e.n(f, u0, -14145496);
            case 12:
                nf6.e(262144);
                return 0;
            case 13:
                if (nf6.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return p0c.p1(f2, p0c.u0(p0c.X5, k0cVar));
            case 14:
                if (!nf6.e(256)) {
                    return p0c.v0(null, p0c.A8, false);
                }
                int v0 = p0c.v0(null, p0c.A8, false);
                if (z) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.825f;
                }
                return p0c.p1(f3, v0);
            case 15:
                if (nf6.e(262144)) {
                    f4 = 0.85f;
                } else {
                    f4 = 0.76f;
                }
                return v7e.n(f4, p0c.u0(p0c.X5, k0cVar), p0c.u0(p0c.De, k0cVar));
            case 16:
                if (nf6.e(262144)) {
                    f5 = 0.85f;
                } else {
                    f5 = 0.76f;
                }
                return v7e.n(f5, p0c.u0(p0c.X5, k0cVar), p0c.u0(p0c.Il, k0cVar));
            case 17:
                if (nf6.e(262144)) {
                    f6 = 0.85f;
                } else {
                    f6 = 0.76f;
                }
                return v7e.n(f6, p0c.u0(p0c.X5, k0cVar), p0c.u0(p0c.Il, k0cVar));
            case 18:
                return 855638016;
            case 19:
                return 1073741824;
            case 20:
                return p0c.p1(0.88f, p0c.u0(p0c.X5, k0cVar));
            case 21:
                int u02 = p0c.u0(p0c.b5, k0cVar);
                if (z) {
                    f7 = 0.82f;
                } else {
                    f7 = 0.78f;
                }
                return p0c.p1(f7, u02);
            case 22:
                return p0c.p1(0.075f, -16777216);
            case 23:
                if (nf6.e(262144)) {
                    f8 = 0.85f;
                } else {
                    f8 = 0.76f;
                }
                return p0c.p1(f8, p0c.u0(p0c.oj, k0cVar));
            case 24:
                int u03 = p0c.u0(p0c.A8, k0cVar);
                if (z) {
                    f9 = 0.85f;
                } else {
                    f9 = 0.825f;
                }
                return p0c.p1(f9, u03);
            case 25:
                if (nf6.e(262144)) {
                    f10 = 0.85f;
                } else {
                    f10 = 0.76f;
                }
                return v7e.n(f10, p0c.u0(p0c.X5, k0cVar), p0c.u0(p0c.Hl, k0cVar));
            case 26:
                if (nf6.e(262144)) {
                    f11 = 0.85f;
                } else {
                    f11 = 0.76f;
                }
                return p0c.p1(f11, p0c.u0(p0c.X5, k0cVar));
            case 27:
                return p0c.p1(0.78f, p0c.u0(p0c.b5, k0cVar));
            default:
                return p0c.p1(0.7f, p0c.u0(p0c.X5, k0cVar));
        }
    }

    @Override
    public final void u(de deVar, int i) {
        switch (this.a) {
            case 0:
                deVar.dismiss();
                return;
            default:
                deVar.dismiss();
                return;
        }
    }
}
