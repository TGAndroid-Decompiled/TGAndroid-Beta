package defpackage;

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
public final class g10 implements pe6, vd, uyb, vyb, wm0, hy7 {
    public final byte a;

    public g10(byte b) {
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
    public final void e(int i, View view) {
        ((c8) view).d(i, i);
    }

    @Override
    public final int g(View view) {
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
            case 2:
                cd3 cd3Var = (cd3) obj;
                ed3 ed3Var = cd3Var.a;
                if (cd3Var == ed3Var.j && ed3Var.n != null) {
                    yj2 yj2Var = ed3Var.p;
                    int i = yj2Var.b;
                    if (i != -1) {
                        long j2 = ((z10) yj2Var.e).f / i;
                        t50 t50Var = ed3Var.t;
                        t50Var.getClass();
                        j = gmc.Z(t50Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    ed3Var.n.x2(gmc.i0(j), ((z10) ed3Var.p.e).f, SystemClock.elapsedRealtime() - ed3Var.Z);
                    return;
                }
                return;
            case 3:
                d50 d50Var2 = ((cd3) obj).a.n;
                if (d50Var2 != null) {
                    d50Var2.C(new xl5((byte) 14));
                    return;
                }
                return;
            case 4:
                cd3 cd3Var2 = (cd3) obj;
                ed3 ed3Var2 = cd3Var2.a;
                if (cd3Var2 == ed3Var2.j && (d50Var = ed3Var2.n) != null && ed3Var2.R) {
                    d50Var.n2();
                    return;
                }
                return;
            case 5:
                cd3 cd3Var3 = (cd3) obj;
                ed3 ed3Var3 = cd3Var3.a;
                if (cd3Var3 == ed3Var3.j && ed3Var3.P) {
                    ed3Var3.Q = true;
                    return;
                }
                return;
            default:
                d50 d50Var3 = ((bd3) obj).a.n;
                if (d50Var3 != null) {
                    d50Var3.h1();
                    return;
                }
                return;
        }
    }

    @Override
    public final int m(rxb rxbVar, boolean z) {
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
                if (we6.e(262144)) {
                    f = 0.85f;
                } else {
                    f = 0.8f;
                }
                return g4e.m(f, vxb.u0(vxb.U6, rxbVar), vxb.u0(vxb.X5, rxbVar));
            case 11:
                we6.e(262144);
                return 0;
            case 12:
                if (we6.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return vxb.p1(f2, vxb.u0(vxb.X5, rxbVar));
            case 13:
                if (!we6.e(256)) {
                    return vxb.v0(null, vxb.A8, false);
                }
                int v0 = vxb.v0(null, vxb.A8, false);
                if (z) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.825f;
                }
                return vxb.p1(f3, v0);
            case 14:
                if (we6.e(262144)) {
                    f4 = 0.85f;
                } else {
                    f4 = 0.76f;
                }
                return g4e.m(f4, vxb.u0(vxb.X5, rxbVar), vxb.u0(vxb.De, rxbVar));
            case 15:
                if (we6.e(262144)) {
                    f5 = 0.85f;
                } else {
                    f5 = 0.76f;
                }
                return g4e.m(f5, vxb.u0(vxb.X5, rxbVar), vxb.u0(vxb.Il, rxbVar));
            case 16:
                if (we6.e(262144)) {
                    f6 = 0.85f;
                } else {
                    f6 = 0.76f;
                }
                return g4e.m(f6, vxb.u0(vxb.X5, rxbVar), vxb.u0(vxb.Il, rxbVar));
            case 17:
                return 855638016;
            case 18:
                return 1073741824;
            case 19:
                return vxb.p1(0.88f, vxb.u0(vxb.X5, rxbVar));
            case 20:
                if (we6.e(262144)) {
                    f7 = 0.82f;
                } else {
                    f7 = 0.76f;
                }
                int u0 = vxb.u0(vxb.X5, rxbVar);
                if (z) {
                    return vxb.p1(0.9f, -15658735);
                }
                return g4e.m(f7, u0, -14145496);
            case 21:
                int u02 = vxb.u0(vxb.b5, rxbVar);
                if (z) {
                    f8 = 0.82f;
                } else {
                    f8 = 0.78f;
                }
                return vxb.p1(f8, u02);
            case 22:
                return vxb.p1(0.075f, -16777216);
            case 23:
                if (we6.e(262144)) {
                    f9 = 0.85f;
                } else {
                    f9 = 0.76f;
                }
                return vxb.p1(f9, vxb.u0(vxb.oj, rxbVar));
            case 24:
                int u03 = vxb.u0(vxb.A8, rxbVar);
                if (z) {
                    f10 = 0.85f;
                } else {
                    f10 = 0.825f;
                }
                return vxb.p1(f10, u03);
            case 25:
                if (we6.e(262144)) {
                    f11 = 0.85f;
                } else {
                    f11 = 0.76f;
                }
                return g4e.m(f11, vxb.u0(vxb.X5, rxbVar), vxb.u0(vxb.Hl, rxbVar));
            case 26:
                if (we6.e(262144)) {
                    f12 = 0.85f;
                } else {
                    f12 = 0.76f;
                }
                return vxb.p1(f12, vxb.u0(vxb.X5, rxbVar));
            case 27:
                return vxb.p1(0.78f, vxb.u0(vxb.b5, rxbVar));
            default:
                return vxb.p1(0.7f, vxb.u0(vxb.X5, rxbVar));
        }
    }

    @Override
    public final void o(de deVar, int i) {
        deVar.dismiss();
    }
}
