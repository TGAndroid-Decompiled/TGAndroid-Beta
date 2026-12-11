package defpackage;

import android.graphics.Typeface;
import android.provider.Settings;
import android.view.View;
import org.telegram.messenger.a;
public class tbd implements qbd, pbd, had {
    public iad E;
    public View F;
    public int G;
    public int H;
    public boolean I;
    public final ab4 a;
    public final ilc b = new ilc(0.0f);
    public final jlc c = new jlc();
    public final jlc d = new jlc();
    public final po e = new po(new int[]{ru7.C});
    public final ym4 f;
    public final Runnable h;
    public boolean n;
    public kbd r;
    public byte s;
    public int w;
    public int x;
    public final sbd y;

    public tbd(Runnable runnable) {
        rbd rbdVar = new rbd(this, (byte) 0);
        ?? obj = new Object();
        obj.c = g36.a;
        obj.d = new cb5(obj, (byte) 26);
        obj.b = rbdVar;
        Typeface typeface = am.a;
        float f = 1.0f;
        try {
            f = Settings.Global.getFloat(a.b.getContentResolver(), "animator_duration_scale", 1.0f);
        } catch (Exception unused) {
        }
        obj.a = f * 250.0f * 1.1f;
        this.f = obj;
        this.s = (byte) 1;
        this.y = new sbd(this, (byte) 0);
        this.h = runnable;
        this.a = new ab4(0, new qec(this, runnable, (byte) 6), jb.w, 250L);
    }

    @Override
    public final void Q() {
        View view = this.F;
        if (view != null) {
            view.postOnAnimation(new sbd(this, (byte) 1));
        }
    }

    @Override
    public final View S() {
        return this.F;
    }

    public final void a() {
        boolean z = this.a.h;
        boolean z2 = this.n;
        po poVar = this.e;
        if (!z2 && z) {
            this.n = true;
            poVar.d();
        }
        if (this.n && !z) {
            this.n = false;
            poVar.e();
        }
    }

    public final float c() {
        iad iadVar = this.E;
        jlc jlcVar = this.d;
        if (iadVar != null && this.H > 0) {
            return Math.max(this.G, jlcVar.d.a);
        }
        return jlcVar.d.a;
    }

    public final float d() {
        iad iadVar = this.E;
        jlc jlcVar = this.c;
        if (iadVar != null && this.H > 0) {
            return Math.max(this.G, jlcVar.d.a);
        }
        return jlcVar.d.a;
    }

    public final int e() {
        if (this.E != null && this.H > 0) {
            return Math.max(this.G, Math.max(f(527).d, this.w));
        }
        return Math.max(f(527).d, this.w);
    }

    public final xv5 f(int i) {
        kbd kbdVar = this.r;
        if (kbdVar != null) {
            return kbdVar.a.f(i);
        }
        return xv5.e;
    }

    public final void g(int i) {
        if (this.w == i && this.s == 0) {
            return;
        }
        am.r(this.y);
        this.x = Math.max(this.w, i);
        this.w = i;
        this.s = (byte) 0;
        j(this.r);
    }

    public final void h(int i) {
        if (i > 0) {
            g(i + am.n);
        } else {
            i(true);
        }
    }

    public final void i(boolean z) {
        byte b;
        if (this.w != 0) {
            sbd sbdVar = this.y;
            am.r(sbdVar);
            if (z) {
                b = 3;
            } else {
                b = 2;
            }
            this.s = b;
            j(this.r);
            if (z) {
                am.g3(sbdVar, 1000L);
            }
        }
    }

    public final void j(kbd kbdVar) {
        boolean z;
        if (this.r != null) {
            z = true;
        } else {
            z = false;
        }
        k(kbdVar, z);
    }

    public final void k(kbd kbdVar, boolean z) {
        xv5 xv5Var;
        xv5 xv5Var2;
        boolean z2;
        g36 g36Var;
        float f;
        int i;
        ab4 ab4Var;
        float f2;
        kbd b = b(kbdVar);
        this.r = b;
        if (b != null) {
            hbd hbdVar = b.a;
            xv5Var = xv5.a(hbdVar.f(647), hbdVar.g(647));
            xv5Var2 = hbdVar.f(8);
        } else {
            xv5Var = xv5.e;
            xv5Var2 = xv5Var;
        }
        ym4 ym4Var = this.f;
        g36 g36Var2 = (g36) ym4Var.c;
        if (xv5Var2.d > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z) {
            if (z2) {
                g36Var = g36.d;
            } else {
                g36Var = g36.a;
            }
        } else if (z2) {
            g36Var = g36.c;
        } else {
            g36Var = g36.b;
        }
        if (g36Var2 != g36Var) {
            ym4Var.a(g36Var, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && xv5Var2.d > 0) {
            this.w = 0;
        }
        xv5 a = xv5.a(xv5Var2, xv5.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        xv5 a2 = xv5.a(xv5Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        ab4 ab4Var2 = this.a;
        jlc jlcVar = this.d;
        jlc jlcVar2 = this.c;
        ilc ilcVar = this.b;
        if (z) {
            if (i5 > 0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (!ilcVar.b(f)) {
                ab4Var = ab4Var2;
                i = i7;
                if (!jlcVar2.b(i9, i8, i7, i6) && !jlcVar.b(i4, i3, i2, i5)) {
                    if (g36Var2 != g36Var) {
                        runnable.run();
                    }
                }
            } else {
                i = i7;
                ab4Var = ab4Var2;
            }
            ab4Var.b();
            ilcVar.c(false);
            jlcVar2.c(false);
            jlcVar.c(false);
            if (i5 > 0) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            ilcVar.c = f2;
            jlcVar2.e(i9, i8, i, i6);
            jlcVar.e(i4, i3, i2, i5);
            ab4 ab4Var3 = ab4Var;
            ab4Var3.c(0.0f);
            ab4Var3.a(1.0f);
        } else {
            float f3 = 0.0f;
            ab4Var2.b();
            if (i5 > 0) {
                f3 = 1.0f;
            }
            ilcVar.d(f3);
            jlcVar2.d(i9, i8, i7, i6);
            jlcVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override
    public final void p(kbd kbdVar) {
        int i;
        kbd b = b(kbdVar);
        if (b != null) {
            i = b.a.f(8).d;
        } else {
            i = 0;
        }
        this.G = i;
        this.h.run();
    }

    @Override
    public final void x() {
        this.H++;
    }

    public kbd b(kbd kbdVar) {
        return kbdVar;
    }
}
