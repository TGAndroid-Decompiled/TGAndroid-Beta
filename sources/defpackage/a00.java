package defpackage;

import android.media.AudioDescriptor;
import android.os.SystemClock;
import android.view.View;
import java.io.IOException;
public final class a00 implements we, hl6, k9c, l9c, q95, mo0 {
    public final byte a;

    public a00(byte b) {
        this.a = b;
    }

    public static AudioDescriptor a(Object obj) {
        return (AudioDescriptor) obj;
    }

    public static void b(Object obj, String str) {
        throw new IOException(str + obj);
    }

    @Override
    public final void c(v0d v0dVar) {
        j3e.e("BaseGlShaderProgram", "Exception caught by default BaseGlShaderProgram errorListener.", v0dVar);
    }

    @Override
    public final void d(int i, View view) {
        ((c8) view).d(i, i);
    }

    @Override
    public final int f(View view) {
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
                uf3 uf3Var = (uf3) obj;
                wf3 wf3Var = uf3Var.a;
                if (uf3Var == wf3Var.j && wf3Var.n != null) {
                    em2 em2Var = wf3Var.p;
                    int i = em2Var.b;
                    if (i != -1) {
                        long j2 = ((k30) em2Var.e).f / i;
                        e70 e70Var = wf3Var.t;
                        e70Var.getClass();
                        j = ayc.e0(e70Var.a.getSampleRate(), j2);
                    } else {
                        j = -9223372036854775807L;
                    }
                    wf3Var.n.w0(ayc.n0(j), ((k30) wf3Var.p.e).f, SystemClock.elapsedRealtime() - wf3Var.Z);
                    return;
                }
                return;
            case 5:
                o60 o60Var2 = ((uf3) obj).a.n;
                if (o60Var2 != 0) {
                    o60Var2.h0(new Object());
                    return;
                }
                return;
            case 6:
                uf3 uf3Var2 = (uf3) obj;
                wf3 wf3Var2 = uf3Var2.a;
                if (uf3Var2 == wf3Var2.j && (o60Var = wf3Var2.n) != null && wf3Var2.R) {
                    o60Var.s0();
                    return;
                }
                return;
            case 7:
                uf3 uf3Var3 = (uf3) obj;
                wf3 wf3Var3 = uf3Var3.a;
                if (uf3Var3 == wf3Var3.j && wf3Var3.P) {
                    wf3Var3.Q = true;
                    return;
                }
                return;
            default:
                o60 o60Var3 = ((tf3) obj).a.n;
                if (o60Var3 != null) {
                    o60Var3.Y();
                    return;
                }
                return;
        }
    }

    @Override
    public final int n(h8c h8cVar, boolean z) {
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
                if (ol6.e(262144)) {
                    f = 0.82f;
                } else {
                    f = 0.76f;
                }
                int u0 = l8c.u0(l8c.X5, h8cVar);
                if (z) {
                    return l8c.q1(0.9f, -15658735);
                }
                return fie.n(f, u0, -14145496);
            case 14:
                ol6.e(262144);
                return 0;
            case 15:
                if (ol6.e(262144)) {
                    f2 = 0.85f;
                } else {
                    f2 = 0.76f;
                }
                return l8c.q1(f2, l8c.u0(l8c.X5, h8cVar));
            case 16:
                if (!ol6.e(256)) {
                    return l8c.v0(null, l8c.A8, false);
                }
                int v0 = l8c.v0(null, l8c.A8, false);
                if (z) {
                    f3 = 0.85f;
                } else {
                    f3 = 0.825f;
                }
                return l8c.q1(f3, v0);
            case 17:
                if (ol6.e(262144)) {
                    f4 = 0.85f;
                } else {
                    f4 = 0.76f;
                }
                return fie.n(f4, l8c.u0(l8c.X5, h8cVar), l8c.u0(l8c.De, h8cVar));
            case 18:
                if (ol6.e(262144)) {
                    f5 = 0.85f;
                } else {
                    f5 = 0.76f;
                }
                return fie.n(f5, l8c.u0(l8c.X5, h8cVar), l8c.u0(l8c.Il, h8cVar));
            case 19:
                if (ol6.e(262144)) {
                    f6 = 0.85f;
                } else {
                    f6 = 0.76f;
                }
                return fie.n(f6, l8c.u0(l8c.X5, h8cVar), l8c.u0(l8c.Il, h8cVar));
            case 20:
                return 855638016;
            case 21:
                return 1073741824;
            case 22:
                return l8c.q1(0.88f, l8c.u0(l8c.X5, h8cVar));
            case 23:
                int u02 = l8c.u0(l8c.b5, h8cVar);
                if (z) {
                    f7 = 0.82f;
                } else {
                    f7 = 0.78f;
                }
                return l8c.q1(f7, u02);
            case 24:
                return l8c.q1(0.075f, -16777216);
            case 25:
                if (ol6.e(262144)) {
                    f8 = 0.85f;
                } else {
                    f8 = 0.76f;
                }
                return l8c.q1(f8, l8c.u0(l8c.oj, h8cVar));
            case 26:
                int u03 = l8c.u0(l8c.A8, h8cVar);
                if (z) {
                    f9 = 0.85f;
                } else {
                    f9 = 0.825f;
                }
                return l8c.q1(f9, u03);
            case 27:
                if (ol6.e(262144)) {
                    f10 = 0.85f;
                } else {
                    f10 = 0.76f;
                }
                return fie.n(f10, l8c.u0(l8c.X5, h8cVar), l8c.u0(l8c.Hl, h8cVar));
            case 28:
                if (ol6.e(262144)) {
                    f11 = 0.85f;
                } else {
                    f11 = 0.76f;
                }
                return l8c.q1(f11, l8c.u0(l8c.X5, h8cVar));
            default:
                return l8c.q1(0.78f, l8c.u0(l8c.b5, h8cVar));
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
