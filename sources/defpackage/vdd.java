package defpackage;

import android.graphics.Typeface;
import android.provider.Settings;
import android.view.View;
import org.telegram.messenger.a;
public class vdd implements tdd, sdd, kcd {
    public lcd E;
    public View F;
    public int G;
    public int H;
    public boolean I;
    public final qb4 a;
    public final inc b = new inc(0.0f);
    public final jnc c = new jnc();
    public final jnc d = new jnc();
    public final qo e = new qo(new int[]{rv7.C});
    public final on4 f;
    public final Runnable h;
    public boolean n;
    public ndd r;
    public byte s;
    public int w;
    public int x;
    public final udd y;

    public vdd(Runnable runnable) {
        q3d q3dVar = new q3d(this, (byte) 2);
        ?? obj = new Object();
        obj.c = e46.a;
        obj.d = new wb5(obj, (byte) 27);
        obj.b = q3dVar;
        Typeface typeface = bm.a;
        float f = 1.0f;
        try {
            f = Settings.Global.getFloat(a.b.getContentResolver(), "animator_duration_scale", 1.0f);
        } catch (Exception unused) {
        }
        obj.a = f * 250.0f * 1.1f;
        this.f = obj;
        this.s = (byte) 1;
        this.y = new udd(this, (byte) 0);
        this.h = runnable;
        this.a = new qb4(0, new qgc(this, runnable, (byte) 6), kb.w, 250L);
    }

    @Override
    public final void Q() {
        View view = this.F;
        if (view != null) {
            view.postOnAnimation(new udd(this, (byte) 1));
        }
    }

    @Override
    public final View S() {
        return this.F;
    }

    public final void a() {
        boolean z = this.a.h;
        boolean z2 = this.n;
        qo qoVar = this.e;
        if (!z2 && z) {
            this.n = true;
            qoVar.d();
        }
        if (this.n && !z) {
            this.n = false;
            qoVar.e();
        }
    }

    public final float c() {
        lcd lcdVar = this.E;
        jnc jncVar = this.d;
        if (lcdVar != null && this.H > 0) {
            return Math.max(this.G, jncVar.d.a);
        }
        return jncVar.d.a;
    }

    public final float d() {
        lcd lcdVar = this.E;
        jnc jncVar = this.c;
        if (lcdVar != null && this.H > 0) {
            return Math.max(this.G, jncVar.d.a);
        }
        return jncVar.d.a;
    }

    public final int e() {
        if (this.E != null && this.H > 0) {
            return Math.max(this.G, Math.max(f(527).d, this.w));
        }
        return Math.max(f(527).d, this.w);
    }

    public final uw5 f(int i) {
        ndd nddVar = this.r;
        if (nddVar != null) {
            return nddVar.a.f(i);
        }
        return uw5.e;
    }

    public final void g(int i) {
        if (this.w == i && this.s == 0) {
            return;
        }
        bm.r(this.y);
        this.x = Math.max(this.w, i);
        this.w = i;
        this.s = (byte) 0;
        j(this.r);
    }

    public final void h(int i) {
        if (i > 0) {
            g(i + bm.n);
        } else {
            i(true);
        }
    }

    public final void i(boolean z) {
        byte b;
        if (this.w != 0) {
            udd uddVar = this.y;
            bm.r(uddVar);
            if (z) {
                b = 3;
            } else {
                b = 2;
            }
            this.s = b;
            j(this.r);
            if (z) {
                bm.g3(uddVar, 1000L);
            }
        }
    }

    public final void j(ndd nddVar) {
        boolean z;
        if (this.r != null) {
            z = true;
        } else {
            z = false;
        }
        k(nddVar, z);
    }

    public final void k(ndd nddVar, boolean z) {
        uw5 uw5Var;
        uw5 uw5Var2;
        boolean z2;
        e46 e46Var;
        float f;
        int i;
        qb4 qb4Var;
        float f2;
        ndd b = b(nddVar);
        this.r = b;
        if (b != null) {
            kdd kddVar = b.a;
            uw5Var = uw5.a(kddVar.f(647), kddVar.g(647));
            uw5Var2 = kddVar.f(8);
        } else {
            uw5Var = uw5.e;
            uw5Var2 = uw5Var;
        }
        on4 on4Var = this.f;
        e46 e46Var2 = (e46) on4Var.c;
        if (uw5Var2.d > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z) {
            if (z2) {
                e46Var = e46.d;
            } else {
                e46Var = e46.a;
            }
        } else if (z2) {
            e46Var = e46.c;
        } else {
            e46Var = e46.b;
        }
        if (e46Var2 != e46Var) {
            on4Var.a(e46Var, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && uw5Var2.d > 0) {
            this.w = 0;
        }
        uw5 a = uw5.a(uw5Var2, uw5.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        uw5 a2 = uw5.a(uw5Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        qb4 qb4Var2 = this.a;
        jnc jncVar = this.d;
        jnc jncVar2 = this.c;
        inc incVar = this.b;
        if (z) {
            if (i5 > 0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (!incVar.b(f)) {
                qb4Var = qb4Var2;
                i = i7;
                if (!jncVar2.b(i9, i8, i7, i6) && !jncVar.b(i4, i3, i2, i5)) {
                    if (e46Var2 != e46Var) {
                        runnable.run();
                    }
                }
            } else {
                i = i7;
                qb4Var = qb4Var2;
            }
            qb4Var.b();
            incVar.c(false);
            jncVar2.c(false);
            jncVar.c(false);
            if (i5 > 0) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            incVar.c = f2;
            jncVar2.e(i9, i8, i, i6);
            jncVar.e(i4, i3, i2, i5);
            qb4 qb4Var3 = qb4Var;
            qb4Var3.c(0.0f);
            qb4Var3.a(1.0f);
        } else {
            float f3 = 0.0f;
            qb4Var2.b();
            if (i5 > 0) {
                f3 = 1.0f;
            }
            incVar.d(f3);
            jncVar2.d(i9, i8, i7, i6);
            jncVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override
    public final void p(ndd nddVar) {
        int i;
        ndd b = b(nddVar);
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

    public ndd b(ndd nddVar) {
        return nddVar;
    }
}
