package defpackage;

import android.graphics.Typeface;
import android.provider.Settings;
import android.view.View;
import org.telegram.messenger.a;
public class o8d implements l8d, k8d, b7d {
    public c7d E;
    public View F;
    public int G;
    public int H;
    public boolean I;
    public final aa4 a;
    public final dic b = new dic(0.0f);
    public final eic c = new eic();
    public final eic d = new eic();
    public final on e = new on((int[]) null);
    public final pl4 f;
    public final Runnable h;
    public boolean n;
    public e8d r;
    public byte s;
    public int w;
    public int x;
    public final n8d y;

    public o8d(Runnable runnable) {
        m8d m8dVar = new m8d(this, (byte) 0);
        ?? obj = new Object();
        obj.c = u06.a;
        obj.d = new kc5(obj, (byte) 22);
        obj.b = m8dVar;
        Typeface typeface = gl.a;
        float f = 1.0f;
        try {
            f = Settings.Global.getFloat(a.b.getContentResolver(), "animator_duration_scale", 1.0f);
        } catch (Exception unused) {
        }
        obj.a = f * 250.0f * 1.1f;
        this.f = obj;
        this.s = (byte) 1;
        this.y = new n8d(this, (byte) 0);
        this.h = runnable;
        this.a = new aa4(0, new pob(this, runnable, (byte) 5), gb.w, 250L);
    }

    @Override
    public final void P() {
        View view = this.F;
        if (view != null) {
            view.postOnAnimation(new n8d(this, (byte) 1));
        }
    }

    @Override
    public final View R() {
        return this.F;
    }

    public final void a() {
        boolean z = this.a.h;
        boolean z2 = this.n;
        on onVar = this.e;
        if (!z2 && z) {
            this.n = true;
            onVar.d();
        }
        if (this.n && !z) {
            this.n = false;
            onVar.e();
        }
    }

    public final float c() {
        c7d c7dVar = this.E;
        eic eicVar = this.d;
        if (c7dVar != null && this.H > 0) {
            return Math.max(this.G, eicVar.d.a);
        }
        return eicVar.d.a;
    }

    public final float d() {
        c7d c7dVar = this.E;
        eic eicVar = this.c;
        if (c7dVar != null && this.H > 0) {
            return Math.max(this.G, eicVar.d.a);
        }
        return eicVar.d.a;
    }

    public final int e() {
        if (this.E != null && this.H > 0) {
            return Math.max(this.G, Math.max(f(527).d, this.w));
        }
        return Math.max(f(527).d, this.w);
    }

    public final lt5 f(int i) {
        e8d e8dVar = this.r;
        if (e8dVar != null) {
            return e8dVar.a.f(i);
        }
        return lt5.e;
    }

    public final void g(int i) {
        if (this.w == i && this.s == 0) {
            return;
        }
        gl.r(this.y);
        this.x = Math.max(this.w, i);
        this.w = i;
        this.s = (byte) 0;
        j(this.r);
    }

    public final void h(int i) {
        if (i > 0) {
            g(i + gl.n);
        } else {
            i(true);
        }
    }

    public final void i(boolean z) {
        byte b;
        if (this.w != 0) {
            n8d n8dVar = this.y;
            gl.r(n8dVar);
            if (z) {
                b = 3;
            } else {
                b = 2;
            }
            this.s = b;
            j(this.r);
            if (z) {
                gl.e3(n8dVar, 1000L);
            }
        }
    }

    public final void j(e8d e8dVar) {
        boolean z;
        if (this.r != null) {
            z = true;
        } else {
            z = false;
        }
        k(e8dVar, z);
    }

    public final void k(e8d e8dVar, boolean z) {
        lt5 lt5Var;
        lt5 lt5Var2;
        boolean z2;
        u06 u06Var;
        float f;
        int i;
        aa4 aa4Var;
        float f2;
        e8d b = b(e8dVar);
        this.r = b;
        if (b != null) {
            b8d b8dVar = b.a;
            lt5Var = lt5.a(b8dVar.f(647), b8dVar.g(647));
            lt5Var2 = b8dVar.f(8);
        } else {
            lt5Var = lt5.e;
            lt5Var2 = lt5Var;
        }
        pl4 pl4Var = this.f;
        u06 u06Var2 = (u06) pl4Var.c;
        if (lt5Var2.d > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z) {
            if (z2) {
                u06Var = u06.d;
            } else {
                u06Var = u06.a;
            }
        } else if (z2) {
            u06Var = u06.c;
        } else {
            u06Var = u06.b;
        }
        if (u06Var2 != u06Var) {
            pl4Var.a(u06Var, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && lt5Var2.d > 0) {
            this.w = 0;
        }
        lt5 a = lt5.a(lt5Var2, lt5.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        lt5 a2 = lt5.a(lt5Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        aa4 aa4Var2 = this.a;
        eic eicVar = this.d;
        eic eicVar2 = this.c;
        dic dicVar = this.b;
        if (z) {
            if (i5 > 0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (!dicVar.b(f)) {
                aa4Var = aa4Var2;
                i = i7;
                if (!eicVar2.b(i9, i8, i7, i6) && !eicVar.b(i4, i3, i2, i5)) {
                    if (u06Var2 != u06Var) {
                        runnable.run();
                    }
                }
            } else {
                i = i7;
                aa4Var = aa4Var2;
            }
            aa4Var.b();
            dicVar.c(false);
            eicVar2.c(false);
            eicVar.c(false);
            if (i5 > 0) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            dicVar.c = f2;
            eicVar2.e(i9, i8, i, i6);
            eicVar.e(i4, i3, i2, i5);
            aa4 aa4Var3 = aa4Var;
            aa4Var3.c(0.0f);
            aa4Var3.a(1.0f);
        } else {
            float f3 = 0.0f;
            aa4Var2.b();
            if (i5 > 0) {
                f3 = 1.0f;
            }
            dicVar.d(f3);
            eicVar2.d(i9, i8, i7, i6);
            eicVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override
    public final void o(e8d e8dVar) {
        int i;
        e8d b = b(e8dVar);
        if (b != null) {
            i = b.a.f(8).d;
        } else {
            i = 0;
        }
        this.G = i;
        this.h.run();
    }

    @Override
    public final void w() {
        this.H++;
    }

    public e8d b(e8d e8dVar) {
        return e8dVar;
    }
}
