package defpackage;

import android.graphics.Typeface;
import android.provider.Settings;
import android.view.View;
import org.telegram.messenger.a;
public class d6d implements a6d, z5d, q4d {
    public r4d E;
    public View F;
    public int G;
    public int H;
    public final w94 a;
    public final cgc b = new cgc(0.0f);
    public final dgc c = new dgc();
    public final dgc d = new dgc();
    public final qo e = new qo((int[]) null);
    public final vk4 f;
    public final Runnable h;
    public boolean n;
    public t5d r;
    public byte s;
    public int w;
    public int x;
    public final c6d y;

    public d6d(Runnable runnable) {
        b6d b6dVar = new b6d(this, (byte) 0);
        ?? obj = new Object();
        obj.c = oz5.a;
        obj.d = new na5(obj, (byte) 24);
        obj.b = b6dVar;
        Typeface typeface = hm.a;
        float f = 1.0f;
        try {
            f = Settings.Global.getFloat(a.b.getContentResolver(), "animator_duration_scale", 1.0f);
        } catch (Exception unused) {
        }
        obj.a = f * 250.0f * 1.1f;
        this.f = obj;
        this.s = (byte) 1;
        this.y = new c6d(this, (byte) 0);
        this.h = runnable;
        this.a = new w94(0, new nmb(this, runnable, (byte) 5), hb.w, 250L);
    }

    @Override
    public final void P() {
        View view = this.F;
        if (view != null) {
            view.postOnAnimation(new c6d(this, (byte) 1));
        }
    }

    @Override
    public final View R() {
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
        r4d r4dVar = this.E;
        dgc dgcVar = this.d;
        if (r4dVar != null && this.H > 0) {
            return Math.max(this.G, dgcVar.d.a);
        }
        return dgcVar.d.a;
    }

    public final float d() {
        r4d r4dVar = this.E;
        dgc dgcVar = this.c;
        if (r4dVar != null && this.H > 0) {
            return Math.max(this.G, dgcVar.d.a);
        }
        return dgcVar.d.a;
    }

    public final int e() {
        if (this.E != null && this.H > 0) {
            return Math.max(this.G, Math.max(f(527).d, this.w));
        }
        return Math.max(f(527).d, this.w);
    }

    public final gs5 f(int i) {
        t5d t5dVar = this.r;
        if (t5dVar != null) {
            return t5dVar.a.f(i);
        }
        return gs5.e;
    }

    public final void g(int i) {
        if (this.w == i && this.s == 0) {
            return;
        }
        hm.r(this.y);
        this.x = Math.max(this.w, i);
        this.w = i;
        this.s = (byte) 0;
        j(this.r);
    }

    public final void h(int i) {
        if (i > 0) {
            g(i + hm.n);
        } else {
            i(true);
        }
    }

    public final void i(boolean z) {
        byte b;
        if (this.w != 0) {
            c6d c6dVar = this.y;
            hm.r(c6dVar);
            if (z) {
                b = 3;
            } else {
                b = 2;
            }
            this.s = b;
            j(this.r);
            if (z) {
                hm.d3(c6dVar, 1000L);
            }
        }
    }

    public final void j(t5d t5dVar) {
        boolean z;
        if (this.r != null) {
            z = true;
        } else {
            z = false;
        }
        k(t5dVar, z);
    }

    public final void k(t5d t5dVar, boolean z) {
        gs5 gs5Var;
        gs5 gs5Var2;
        boolean z2;
        oz5 oz5Var;
        float f;
        int i;
        w94 w94Var;
        float f2;
        t5d b = b(t5dVar);
        this.r = b;
        if (b != null) {
            q5d q5dVar = b.a;
            gs5Var = gs5.a(q5dVar.f(647), q5dVar.g(647));
            gs5Var2 = q5dVar.f(8);
        } else {
            gs5Var = gs5.e;
            gs5Var2 = gs5Var;
        }
        vk4 vk4Var = this.f;
        oz5 oz5Var2 = (oz5) vk4Var.c;
        if (gs5Var2.d > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z) {
            if (z2) {
                oz5Var = oz5.d;
            } else {
                oz5Var = oz5.a;
            }
        } else if (z2) {
            oz5Var = oz5.c;
        } else {
            oz5Var = oz5.b;
        }
        if (oz5Var2 != oz5Var) {
            vk4Var.a(oz5Var, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && gs5Var2.d > 0) {
            this.w = 0;
        }
        gs5 a = gs5.a(gs5Var2, gs5.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        gs5 a2 = gs5.a(gs5Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        w94 w94Var2 = this.a;
        dgc dgcVar = this.d;
        dgc dgcVar2 = this.c;
        cgc cgcVar = this.b;
        if (z) {
            if (i5 > 0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (!cgcVar.b(f)) {
                w94Var = w94Var2;
                i = i7;
                if (!dgcVar2.b(i9, i8, i7, i6) && !dgcVar.b(i4, i3, i2, i5)) {
                    if (oz5Var2 != oz5Var) {
                        runnable.run();
                    }
                }
            } else {
                i = i7;
                w94Var = w94Var2;
            }
            w94Var.b();
            cgcVar.c(false);
            dgcVar2.c(false);
            dgcVar.c(false);
            if (i5 > 0) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            cgcVar.c = f2;
            dgcVar2.e(i9, i8, i, i6);
            dgcVar.e(i4, i3, i2, i5);
            w94 w94Var3 = w94Var;
            w94Var3.c(0.0f);
            w94Var3.a(1.0f);
        } else {
            float f3 = 0.0f;
            w94Var2.b();
            if (i5 > 0) {
                f3 = 1.0f;
            }
            cgcVar.d(f3);
            dgcVar2.d(i9, i8, i7, i6);
            dgcVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override
    public final void o(t5d t5dVar) {
        int i;
        t5d b = b(t5dVar);
        if (b != null) {
            i = b.a.f(8).d;
        } else {
            i = 0;
        }
        this.G = i;
        this.h.run();
    }

    @Override
    public final void v() {
        this.H++;
    }

    public t5d b(t5d t5dVar) {
        return t5dVar;
    }
}
