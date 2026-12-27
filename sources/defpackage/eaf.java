package defpackage;

import android.view.View;
public class eaf implements caf, baf, t8f {
    public u8f H;
    public View I;
    public int J;
    public int K;
    public boolean L;
    public final bg4 a;
    public final bie b = new bie(0.0f);
    public final cie c = new cie();
    public final cie d = new cie();
    public final pp e = new pp(new int[]{e38.C});
    public final fs4 f;
    public final Runnable h;
    public boolean n;
    public w9f r;
    public byte s;
    public int w;
    public int x;
    public final daf y;

    public eaf(Runnable runnable) {
        gue gueVar = new gue(this, (byte) 4);
        ?? obj = new Object();
        obj.c = la6.a;
        obj.d = new m46(obj, (byte) 3);
        obj.b = gueVar;
        obj.a = an.x0() * 250.0f * 1.1f;
        this.f = obj;
        this.s = (byte) 1;
        this.y = new daf(this, (byte) 0);
        this.h = runnable;
        this.a = new bg4(0, new l8b(this, runnable, false, (byte) 10), kb.w, 250L);
    }

    @Override
    public final void V() {
        View view = this.I;
        if (view != null) {
            view.postOnAnimation(new daf(this, (byte) 1));
        }
    }

    @Override
    public final View X() {
        return this.I;
    }

    public final void a() {
        boolean z = this.a.h;
        boolean z2 = this.n;
        pp ppVar = this.e;
        if (!z2 && z) {
            this.n = true;
            ppVar.d();
        }
        if (this.n && !z) {
            this.n = false;
            ppVar.e();
        }
    }

    public final float c() {
        u8f u8fVar = this.H;
        cie cieVar = this.d;
        if (u8fVar != null && this.K > 0) {
            return Math.max(this.J, cieVar.d.a);
        }
        return cieVar.d.a;
    }

    public final float d() {
        u8f u8fVar = this.H;
        cie cieVar = this.c;
        if (u8fVar != null && this.K > 0) {
            return Math.max(this.J, cieVar.d.a);
        }
        return cieVar.d.a;
    }

    public final int e() {
        if (this.H != null && this.K > 0) {
            return Math.max(this.J, Math.max(f(527).d, this.w));
        }
        return Math.max(f(527).d, this.w);
    }

    public final t26 f(int i) {
        w9f w9fVar = this.r;
        if (w9fVar != null) {
            return w9fVar.a.f(i);
        }
        return t26.e;
    }

    public final void g(int i) {
        if (this.w == i && this.s == 0) {
            return;
        }
        an.r(this.y);
        this.x = Math.max(this.w, i);
        this.w = i;
        this.s = (byte) 0;
        j(this.r);
    }

    public final void h(int i) {
        if (i > 0) {
            g(i + an.n);
        } else {
            i(true);
        }
    }

    public final void i(boolean z) {
        byte b;
        if (this.w != 0) {
            daf dafVar = this.y;
            an.r(dafVar);
            if (z) {
                b = 3;
            } else {
                b = 2;
            }
            this.s = b;
            j(this.r);
            if (z) {
                an.i3(dafVar, 1000L);
            }
        }
    }

    public final void j(w9f w9fVar) {
        boolean z;
        if (this.r != null) {
            z = true;
        } else {
            z = false;
        }
        k(w9fVar, z);
    }

    public final void k(w9f w9fVar, boolean z) {
        t26 t26Var;
        t26 t26Var2;
        boolean z2;
        la6 la6Var;
        float f;
        int i;
        bg4 bg4Var;
        float f2;
        w9f b = b(w9fVar);
        this.r = b;
        if (b != null) {
            t9f t9fVar = b.a;
            t26Var = t26.a(t9fVar.f(647), t9fVar.g(647));
            t26Var2 = t9fVar.f(8);
        } else {
            t26Var = t26.e;
            t26Var2 = t26Var;
        }
        fs4 fs4Var = this.f;
        la6 la6Var2 = (la6) fs4Var.c;
        if (t26Var2.d > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z) {
            if (z2) {
                la6Var = la6.d;
            } else {
                la6Var = la6.a;
            }
        } else if (z2) {
            la6Var = la6.c;
        } else {
            la6Var = la6.b;
        }
        if (la6Var2 != la6Var) {
            fs4Var.a(la6Var, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && t26Var2.d > 0) {
            this.w = 0;
        }
        t26 a = t26.a(t26Var2, t26.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        t26 a2 = t26.a(t26Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        bg4 bg4Var2 = this.a;
        cie cieVar = this.d;
        cie cieVar2 = this.c;
        bie bieVar = this.b;
        if (z) {
            if (i5 > 0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (!bieVar.b(f)) {
                bg4Var = bg4Var2;
                i = i7;
                if (!cieVar2.b(i9, i8, i7, i6) && !cieVar.b(i4, i3, i2, i5)) {
                    if (la6Var2 != la6Var) {
                        runnable.run();
                    }
                }
            } else {
                i = i7;
                bg4Var = bg4Var2;
            }
            bg4Var.b();
            bieVar.c(false);
            cieVar2.c(false);
            cieVar.c(false);
            if (i5 > 0) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            bieVar.c = f2;
            cieVar2.e(i9, i8, i, i6);
            cieVar.e(i4, i3, i2, i5);
            bg4 bg4Var3 = bg4Var;
            bg4Var3.c(0.0f);
            bg4Var3.a(1.0f);
        } else {
            float f3 = 0.0f;
            bg4Var2.b();
            if (i5 > 0) {
                f3 = 1.0f;
            }
            bieVar.d(f3);
            cieVar2.d(i9, i8, i7, i6);
            cieVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override
    public final void q(w9f w9fVar) {
        int i;
        w9f b = b(w9fVar);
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

    public w9f b(w9f w9fVar) {
        return w9fVar;
    }
}
