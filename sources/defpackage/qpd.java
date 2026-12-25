package defpackage;

import android.view.View;
public class qpd implements opd, npd, eod {
    public fod H;
    public View I;
    public int J;
    public int K;
    public boolean L;
    public final gg4 a;
    public final nxc b = new nxc(0.0f);
    public final oxc c = new oxc();
    public final oxc d = new oxc();
    public final rp e = new rp(new int[]{v28.C});
    public final ls4 f;
    public final Runnable h;
    public boolean n;
    public ipd r;
    public byte s;
    public int w;
    public int x;
    public final ppd y;

    public qpd(Runnable runnable) {
        p9d p9dVar = new p9d(this, (byte) 4);
        ?? obj = new Object();
        obj.c = qa6.a;
        obj.d = new q46(obj, (byte) 5);
        obj.b = p9dVar;
        obj.a = cn.x0() * 250.0f * 1.1f;
        this.f = obj;
        this.s = (byte) 1;
        this.y = new ppd(this, (byte) 0);
        this.h = runnable;
        this.a = new gg4(0, new t7b(this, runnable, false, (byte) 10), kb.w, 250L);
    }

    @Override
    public final void V() {
        View view = this.I;
        if (view != null) {
            view.postOnAnimation(new ppd(this, (byte) 1));
        }
    }

    @Override
    public final View X() {
        return this.I;
    }

    public final void a() {
        boolean z = this.a.h;
        boolean z2 = this.n;
        rp rpVar = this.e;
        if (!z2 && z) {
            this.n = true;
            rpVar.d();
        }
        if (this.n && !z) {
            this.n = false;
            rpVar.e();
        }
    }

    public final float c() {
        fod fodVar = this.H;
        oxc oxcVar = this.d;
        if (fodVar != null && this.K > 0) {
            return Math.max(this.J, oxcVar.d.a);
        }
        return oxcVar.d.a;
    }

    public final float d() {
        fod fodVar = this.H;
        oxc oxcVar = this.c;
        if (fodVar != null && this.K > 0) {
            return Math.max(this.J, oxcVar.d.a);
        }
        return oxcVar.d.a;
    }

    public final int e() {
        if (this.H != null && this.K > 0) {
            return Math.max(this.J, Math.max(f(527).d, this.w));
        }
        return Math.max(f(527).d, this.w);
    }

    public final x26 f(int i) {
        ipd ipdVar = this.r;
        if (ipdVar != null) {
            return ipdVar.a.f(i);
        }
        return x26.e;
    }

    public final void g(int i) {
        if (this.w == i && this.s == 0) {
            return;
        }
        cn.r(this.y);
        this.x = Math.max(this.w, i);
        this.w = i;
        this.s = (byte) 0;
        j(this.r);
    }

    public final void h(int i) {
        if (i > 0) {
            g(i + cn.n);
        } else {
            i(true);
        }
    }

    public final void i(boolean z) {
        byte b;
        if (this.w != 0) {
            ppd ppdVar = this.y;
            cn.r(ppdVar);
            if (z) {
                b = 3;
            } else {
                b = 2;
            }
            this.s = b;
            j(this.r);
            if (z) {
                cn.h3(ppdVar, 1000L);
            }
        }
    }

    public final void j(ipd ipdVar) {
        boolean z;
        if (this.r != null) {
            z = true;
        } else {
            z = false;
        }
        k(ipdVar, z);
    }

    public final void k(ipd ipdVar, boolean z) {
        x26 x26Var;
        x26 x26Var2;
        boolean z2;
        qa6 qa6Var;
        float f;
        int i;
        gg4 gg4Var;
        float f2;
        ipd b = b(ipdVar);
        this.r = b;
        if (b != null) {
            fpd fpdVar = b.a;
            x26Var = x26.a(fpdVar.f(647), fpdVar.g(647));
            x26Var2 = fpdVar.f(8);
        } else {
            x26Var = x26.e;
            x26Var2 = x26Var;
        }
        ls4 ls4Var = this.f;
        qa6 qa6Var2 = (qa6) ls4Var.c;
        if (x26Var2.d > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z) {
            if (z2) {
                qa6Var = qa6.d;
            } else {
                qa6Var = qa6.a;
            }
        } else if (z2) {
            qa6Var = qa6.c;
        } else {
            qa6Var = qa6.b;
        }
        if (qa6Var2 != qa6Var) {
            ls4Var.a(qa6Var, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && x26Var2.d > 0) {
            this.w = 0;
        }
        x26 a = x26.a(x26Var2, x26.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        x26 a2 = x26.a(x26Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        gg4 gg4Var2 = this.a;
        oxc oxcVar = this.d;
        oxc oxcVar2 = this.c;
        nxc nxcVar = this.b;
        if (z) {
            if (i5 > 0) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            if (!nxcVar.b(f)) {
                gg4Var = gg4Var2;
                i = i7;
                if (!oxcVar2.b(i9, i8, i7, i6) && !oxcVar.b(i4, i3, i2, i5)) {
                    if (qa6Var2 != qa6Var) {
                        runnable.run();
                    }
                }
            } else {
                i = i7;
                gg4Var = gg4Var2;
            }
            gg4Var.b();
            nxcVar.c(false);
            oxcVar2.c(false);
            oxcVar.c(false);
            if (i5 > 0) {
                f2 = 1.0f;
            } else {
                f2 = 0.0f;
            }
            nxcVar.c = f2;
            oxcVar2.e(i9, i8, i, i6);
            oxcVar.e(i4, i3, i2, i5);
            gg4 gg4Var3 = gg4Var;
            gg4Var3.c(0.0f);
            gg4Var3.a(1.0f);
        } else {
            float f3 = 0.0f;
            gg4Var2.b();
            if (i5 > 0) {
                f3 = 1.0f;
            }
            nxcVar.d(f3);
            oxcVar2.d(i9, i8, i7, i6);
            oxcVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override
    public final void q(ipd ipdVar) {
        int i;
        ipd b = b(ipdVar);
        if (b != null) {
            i = b.a.f(8).d;
        } else {
            i = 0;
        }
        this.J = i;
        this.h.run();
    }

    @Override
    public final void z() {
        this.K++;
    }

    public ipd b(ipd ipdVar) {
        return ipdVar;
    }
}
