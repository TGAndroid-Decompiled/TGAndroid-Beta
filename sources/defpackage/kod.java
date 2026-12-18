package defpackage;

import android.graphics.Typeface;
import android.provider.Settings;
import android.view.View;
import org.telegram.messenger.a;
public class kod implements iod, hod, zmd {
    public and H;
    public View I;
    public int J;
    public int K;
    public boolean L;
    public final ef4 a;
    public final jwc b = new jwc(0.0f);
    public final kwc c = new kwc();
    public final kwc d = new kwc();
    public final ro e = new ro(new int[]{v18.C});
    public final hr4 f;
    public final Runnable h;
    public boolean n;
    public cod r;
    public byte s;
    public int w;
    public int x;
    public final jod y;

    public kod(Runnable runnable) {
        pdd pddVar = new pdd(this, (byte) 3);
        ?? obj = new Object();
        obj.c = l96.a;
        obj.d = new ff5(obj, (byte) 27);
        obj.b = pddVar;
        Typeface typeface = cm.a;
        float f = 1.0f;
        try {
            f = Settings.Global.getFloat(a.b.getContentResolver(), "animator_duration_scale", 1.0f);
        } catch (Exception unused) {
        }
        obj.a = f * 250.0f * 1.1f;
        this.f = obj;
        this.s = (byte) 1;
        this.y = new jod(this, (byte) 0);
        this.h = runnable;
        this.a = new ef4(0, new iga(this, runnable, false, (byte) 13), kb.w, 250L);
    }

    @Override
    public final void V() {
        View view = this.I;
        if (view != null) {
            view.postOnAnimation(new jod(this, (byte) 1));
        }
    }

    @Override
    public final View X() {
        return this.I;
    }

    public final void a() {
        boolean z = this.a.h;
        boolean z2 = this.n;
        ro roVar = this.e;
        if (!z2 && z) {
            this.n = true;
            roVar.d();
        }
        if (this.n && !z) {
            this.n = false;
            roVar.e();
        }
    }

    public final float c() {
        and andVar = this.H;
        kwc kwcVar = this.d;
        if (andVar != null && this.K > 0) {
            return Math.max(this.J, kwcVar.d.a);
        }
        return kwcVar.d.a;
    }

    public final float d() {
        and andVar = this.H;
        kwc kwcVar = this.c;
        if (andVar != null && this.K > 0) {
            return Math.max(this.J, kwcVar.d.a);
        }
        return kwcVar.d.a;
    }

    public final int e() {
        if (this.H != null && this.K > 0) {
            return Math.max(this.J, Math.max(f(527).d, this.w));
        }
        return Math.max(f(527).d, this.w);
    }

    public final u16 f(int i) {
        cod codVar = this.r;
        if (codVar != null) {
            return codVar.a.f(i);
        }
        return u16.e;
    }

    public final void g(int i) {
        if (this.w == i && this.s == 0) {
            return;
        }
        cm.r(this.y);
        this.x = Math.max(this.w, i);
        this.w = i;
        this.s = (byte) 0;
        j(this.r);
    }

    public final void h(int i) {
        if (i > 0) {
            g(i + cm.n);
        } else {
            i(true);
        }
    }

    public final void i(boolean z) {
        byte b;
        if (this.w != 0) {
            jod jodVar = this.y;
            cm.r(jodVar);
            if (z) {
                b = 3;
            } else {
                b = 2;
            }
            this.s = b;
            j(this.r);
            if (z) {
                cm.g3(jodVar, 1000L);
            }
        }
    }

    public final void j(cod codVar) {
        boolean z;
        if (this.r != null) {
            z = true;
        } else {
            z = false;
        }
        k(codVar, z);
    }

    public final void k(cod codVar, boolean z) {
        u16 u16Var;
        u16 u16Var2;
        boolean z2;
        l96 l96Var;
        float f;
        int i;
        ef4 ef4Var;
        float f2;
        cod b = b(codVar);
        this.r = b;
        if (b != null) {
            znd zndVar = b.a;
            u16Var = u16.a(zndVar.f(647), zndVar.g(647));
            u16Var2 = zndVar.f(8);
        } else {
            u16Var = u16.e;
            u16Var2 = u16Var;
        }
        hr4 hr4Var = this.f;
        l96 l96Var2 = (l96) hr4Var.c;
        if (u16Var2.d > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z) {
            if (z2) {
                l96Var = l96.d;
            } else {
                l96Var = l96.a;
            }
        } else if (z2) {
            l96Var = l96.c;
        } else {
            l96Var = l96.b;
        }
        if (l96Var2 != l96Var) {
            hr4Var.a(l96Var, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && u16Var2.d > 0) {
            this.w = 0;
        }
        u16 a = u16.a(u16Var2, u16.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        u16 a2 = u16.a(u16Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        ef4 ef4Var2 = this.a;
        kwc kwcVar = this.d;
        kwc kwcVar2 = this.c;
        jwc jwcVar = this.b;
        if (z) {
            if (i5 > 0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (!jwcVar.b(f)) {
                ef4Var = ef4Var2;
                i = i7;
                if (!kwcVar2.b(i9, i8, i7, i6) && !kwcVar.b(i4, i3, i2, i5)) {
                    if (l96Var2 != l96Var) {
                        runnable.run();
                    }
                }
            } else {
                i = i7;
                ef4Var = ef4Var2;
            }
            ef4Var.b();
            jwcVar.c(false);
            kwcVar2.c(false);
            kwcVar.c(false);
            if (i5 > 0) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            jwcVar.c = f2;
            kwcVar2.e(i9, i8, i, i6);
            kwcVar.e(i4, i3, i2, i5);
            ef4 ef4Var3 = ef4Var;
            ef4Var3.c(0.0f);
            ef4Var3.a(1.0f);
        } else {
            float f3 = 0.0f;
            ef4Var2.b();
            if (i5 > 0) {
                f3 = 1.0f;
            }
            jwcVar.d(f3);
            kwcVar2.d(i9, i8, i7, i6);
            kwcVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override
    public final void q(cod codVar) {
        int i;
        cod b = b(codVar);
        if (b != null) {
            i = b.a.f(8).d;
        } else {
            i = 0;
        }
        this.J = i;
        this.h.run();
    }

    @Override
    public final void y() {
        this.K++;
    }

    public cod b(cod codVar) {
        return codVar;
    }
}
