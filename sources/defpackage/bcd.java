package defpackage;

import android.graphics.Typeface;
import android.provider.Settings;
import android.view.View;
import org.telegram.messenger.a;
public class bcd implements ybd, xbd, pad {
    public qad E;
    public View F;
    public int G;
    public int H;
    public boolean I;
    public final bb4 a;
    public final rlc b = new rlc(0.0f);
    public final slc c = new slc();
    public final slc d = new slc();
    public final po e = new po((int[]) null);
    public final zm4 f;
    public final Runnable h;
    public boolean n;
    public sbd r;
    public byte s;
    public int w;
    public int x;
    public final acd y;

    public bcd(Runnable runnable) {
        zbd zbdVar = new zbd(this, (byte) 0);
        ?? obj = new Object();
        obj.c = i36.a;
        obj.d = new k75(obj, (byte) 28);
        obj.b = zbdVar;
        Typeface typeface = bm.a;
        float f = 1.0f;
        try {
            f = Settings.Global.getFloat(a.b.getContentResolver(), "animator_duration_scale", 1.0f);
        } catch (Exception unused) {
        }
        obj.a = f * 250.0f * 1.1f;
        this.f = obj;
        this.s = (byte) 1;
        this.y = new acd(this, (byte) 0);
        this.h = runnable;
        this.a = new bb4(0, new vec(this, runnable, (byte) 6), kb.w, 250L);
    }

    @Override
    public final void Q() {
        View view = this.F;
        if (view != null) {
            view.postOnAnimation(new acd(this, (byte) 1));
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
        qad qadVar = this.E;
        slc slcVar = this.d;
        if (qadVar != null && this.H > 0) {
            return Math.max(this.G, slcVar.d.a);
        }
        return slcVar.d.a;
    }

    public final float d() {
        qad qadVar = this.E;
        slc slcVar = this.c;
        if (qadVar != null && this.H > 0) {
            return Math.max(this.G, slcVar.d.a);
        }
        return slcVar.d.a;
    }

    public final int e() {
        if (this.E != null && this.H > 0) {
            return Math.max(this.G, Math.max(f(527).d, this.w));
        }
        return Math.max(f(527).d, this.w);
    }

    public final yv5 f(int i) {
        sbd sbdVar = this.r;
        if (sbdVar != null) {
            return sbdVar.a.f(i);
        }
        return yv5.e;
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
            acd acdVar = this.y;
            bm.r(acdVar);
            if (z) {
                b = 3;
            } else {
                b = 2;
            }
            this.s = b;
            j(this.r);
            if (z) {
                bm.g3(acdVar, 1000L);
            }
        }
    }

    public final void j(sbd sbdVar) {
        boolean z;
        if (this.r != null) {
            z = true;
        } else {
            z = false;
        }
        k(sbdVar, z);
    }

    public final void k(sbd sbdVar, boolean z) {
        yv5 yv5Var;
        yv5 yv5Var2;
        boolean z2;
        i36 i36Var;
        float f;
        int i;
        bb4 bb4Var;
        float f2;
        sbd b = b(sbdVar);
        this.r = b;
        if (b != null) {
            pbd pbdVar = b.a;
            yv5Var = yv5.a(pbdVar.f(647), pbdVar.g(647));
            yv5Var2 = pbdVar.f(8);
        } else {
            yv5Var = yv5.e;
            yv5Var2 = yv5Var;
        }
        zm4 zm4Var = this.f;
        i36 i36Var2 = (i36) zm4Var.c;
        if (yv5Var2.d > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z) {
            if (z2) {
                i36Var = i36.d;
            } else {
                i36Var = i36.a;
            }
        } else if (z2) {
            i36Var = i36.c;
        } else {
            i36Var = i36.b;
        }
        if (i36Var2 != i36Var) {
            zm4Var.a(i36Var, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && yv5Var2.d > 0) {
            this.w = 0;
        }
        yv5 a = yv5.a(yv5Var2, yv5.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        yv5 a2 = yv5.a(yv5Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        bb4 bb4Var2 = this.a;
        slc slcVar = this.d;
        slc slcVar2 = this.c;
        rlc rlcVar = this.b;
        if (z) {
            if (i5 > 0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (!rlcVar.b(f)) {
                bb4Var = bb4Var2;
                i = i7;
                if (!slcVar2.b(i9, i8, i7, i6) && !slcVar.b(i4, i3, i2, i5)) {
                    if (i36Var2 != i36Var) {
                        runnable.run();
                    }
                }
            } else {
                i = i7;
                bb4Var = bb4Var2;
            }
            bb4Var.b();
            rlcVar.c(false);
            slcVar2.c(false);
            slcVar.c(false);
            if (i5 > 0) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            rlcVar.c = f2;
            slcVar2.e(i9, i8, i, i6);
            slcVar.e(i4, i3, i2, i5);
            bb4 bb4Var3 = bb4Var;
            bb4Var3.c(0.0f);
            bb4Var3.a(1.0f);
        } else {
            float f3 = 0.0f;
            bb4Var2.b();
            if (i5 > 0) {
                f3 = 1.0f;
            }
            rlcVar.d(f3);
            slcVar2.d(i9, i8, i7, i6);
            slcVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override
    public final void p(sbd sbdVar) {
        int i;
        sbd b = b(sbdVar);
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

    public sbd b(sbd sbdVar) {
        return sbdVar;
    }
}
