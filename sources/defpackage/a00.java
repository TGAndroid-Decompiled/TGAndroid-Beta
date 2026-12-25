package defpackage;

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
import java.io.IOException;
public final class a00 implements we, fl6, c8c, d8c, o95, lo0 {
    public final byte a;

    public a00(byte b) {
        this.a = b;
    }

    public static AudioDescriptor b(Object obj) {
        return (AudioDescriptor) obj;
    }

    public static void e(Object obj, String str) {
        throw new IOException(str + obj);
    }

    @Override
    public final void a(int i, View view) {
        ((c8) view).d(i, i);
    }

    @Override
    public final void c(jzc jzcVar) {
        b2e.e("BaseGlShaderProgram", "Exception caught by default BaseGlShaderProgram errorListener.", jzcVar);
    }

    @Override
    public final int d(View view) {
        c8 c8Var = (c8) view;
        if (c8Var.getTextView() != null) {
            return c8Var.getTextView().getCurrentTextColor();
        }
        return 0;
    }

    @Override
    public final void invoke(Object obj) {
        long j;
        o60 o60Var;
        switch (this.a) {
            case 4:
                sf3 sf3Var = (sf3) obj;
                uf3 uf3Var = sf3Var.a;
                if (sf3Var == uf3Var.j && uf3Var.n != null) {
                    cm2 cm2Var = uf3Var.p;
                    int i = cm2Var.b;
                    if (i != -1) {
                        long j2 = ((k30) cm2Var.e).f / i;
                        e70 e70Var = uf3Var.t;
                        e70Var.getClass();
                        j = swc.e0(e70Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    uf3Var.n.v0(swc.n0(j), ((k30) uf3Var.p.e).f, SystemClock.elapsedRealtime() - uf3Var.Z);
                    return;
                }
                return;
            case 5:
                o60 o60Var2 = ((sf3) obj).a.n;
                if (o60Var2 != 0) {
                    o60Var2.g0(new Object());
                    return;
                }
                return;
            case 6:
                sf3 sf3Var2 = (sf3) obj;
                uf3 uf3Var2 = sf3Var2.a;
                if (sf3Var2 == uf3Var2.j && (o60Var = uf3Var2.n) != null && uf3Var2.R) {
                    o60Var.s0();
                    return;
                }
                return;
            case 7:
                sf3 sf3Var3 = (sf3) obj;
                uf3 uf3Var3 = sf3Var3.a;
                if (sf3Var3 == uf3Var3.j && uf3Var3.P) {
                    uf3Var3.Q = true;
                    return;
                }
                return;
            default:
                o60 o60Var3 = ((rf3) obj).a.n;
                if (o60Var3 != null) {
                    o60Var3.Y();
                    return;
                }
                return;
        }
    }

    @Override
    public final int n(z6c z6cVar, boolean z) {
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
            case 13:
                if (ml6.e(262144)) {
                    f = 0.82f;
                } else {
                    f = 0.76f;
                }
                int u0 = d7c.u0(d7c.X5, z6cVar);
                if (z) {
                    return d7c.q1(0.9f, -15658735);
                }
                return che.n(f, u0, -14145496);
            case 14:
                ml6.e(262144);
                return 0;
            case 15:
                if (ml6.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return d7c.q1(f2, d7c.u0(d7c.X5, z6cVar));
            case 16:
                if (!ml6.e(256)) {
                    return d7c.v0(null, d7c.A8, false);
                }
                int v0 = d7c.v0(null, d7c.A8, false);
                if (z) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.825f;
                }
                return d7c.q1(f3, v0);
            case 17:
                if (ml6.e(262144)) {
                    f4 = 0.85f;
                } else {
                    f4 = 0.76f;
                }
                return che.n(f4, d7c.u0(d7c.X5, z6cVar), d7c.u0(d7c.De, z6cVar));
            case 18:
                if (ml6.e(262144)) {
                    f5 = 0.85f;
                } else {
                    f5 = 0.76f;
                }
                return che.n(f5, d7c.u0(d7c.X5, z6cVar), d7c.u0(d7c.Il, z6cVar));
            case 19:
                if (ml6.e(262144)) {
                    f6 = 0.85f;
                } else {
                    f6 = 0.76f;
                }
                return che.n(f6, d7c.u0(d7c.X5, z6cVar), d7c.u0(d7c.Il, z6cVar));
            case 20:
                return 855638016;
            case 21:
                return 1073741824;
            case 22:
                return d7c.q1(0.88f, d7c.u0(d7c.X5, z6cVar));
            case 23:
                int u02 = d7c.u0(d7c.b5, z6cVar);
                if (z) {
                    f7 = 0.82f;
                } else {
                    f7 = 0.78f;
                }
                return d7c.q1(f7, u02);
            case 24:
                return d7c.q1(0.075f, -16777216);
            case 25:
                if (ml6.e(262144)) {
                    f8 = 0.85f;
                } else {
                    f8 = 0.76f;
                }
                return d7c.q1(f8, d7c.u0(d7c.oj, z6cVar));
            case 26:
                int u03 = d7c.u0(d7c.A8, z6cVar);
                if (z) {
                    f9 = 0.85f;
                } else {
                    f9 = 0.825f;
                }
                return d7c.q1(f9, u03);
            case 27:
                if (ml6.e(262144)) {
                    f10 = 0.85f;
                } else {
                    f10 = 0.76f;
                }
                return che.n(f10, d7c.u0(d7c.X5, z6cVar), d7c.u0(d7c.Hl, z6cVar));
            case 28:
                if (ml6.e(262144)) {
                    f11 = 0.85f;
                } else {
                    f11 = 0.76f;
                }
                return d7c.q1(f11, d7c.u0(d7c.X5, z6cVar));
            default:
                return d7c.q1(0.78f, d7c.u0(d7c.b5, z6cVar));
        }
    }

    @Override
    public final void y(ef efVar, int i) {
        switch (this.a) {
            case 1:
                efVar.dismiss();
                return;
            default:
                efVar.dismiss();
                return;
        }
    }
}
