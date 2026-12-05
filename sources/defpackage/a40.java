package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class a40 {
    public boolean a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public a40(Context context, byte b) {
        switch (b) {
            case 2:
                this.b = context;
                this.c = r00.f;
                return;
            default:
                this.d = c40.a;
                this.a = true;
                this.g = f40.H;
                this.b = context;
                return;
        }
    }

    public static void n(y54 y54Var) {
        ?? obj = new Object();
        obj.b = new kx2(obj, (byte) 0);
        obj.d = y54Var;
        int i = nic.t0;
        obj.g = new be2(obj, (byte) 17);
        obj.f = ix2.r(i);
        obj.e = rt7.f(i);
        obj.c = new Handler(Looper.myLooper());
        if (!obj.o(false)) {
            ((rt7) obj.e).a((kx2) obj.b, rt7.N);
            ((Handler) obj.c).postDelayed((be2) obj.g, 1000L);
        }
    }

    public final a40 a(ifa ifaVar) {
        a40 a40Var;
        a40[] a40VarArr = (a40[]) this.e;
        ifaVar.getClass();
        w06 w06Var = (w06) this.c;
        rbd b = tbf.b(w06Var, ifaVar);
        char c = b.a;
        m41 m41Var = (m41) this.b;
        m41Var.k(c);
        m41Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = ifaVar.a();
            }
            m41Var.j();
            m41Var.l(str);
            m41Var.k(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        if (((rbd) this.d) == b) {
            return this;
        }
        if (a40VarArr != null && (a40Var = a40VarArr[b.ordinal()]) != null) {
            return a40Var;
        }
        return new a40(m41Var, w06Var, b, a40VarArr);
    }

    public final ic3 b() {
        boolean z;
        r00 r00Var;
        Context context = (Context) this.b;
        boolean z2 = true;
        q4f.p(!this.a);
        this.a = true;
        if (((z17) this.d) == null) {
            this.d = new z17(new n30[0]);
        }
        k50 k50Var = (k50) this.f;
        ec3 ec3Var = (ec3) this.g;
        if (k50Var == null) {
            if (ec3Var == null) {
                this.g = new ec3(context);
            }
            if (((il7) this.e) == null) {
                this.e = il7.b;
            }
            s6d s6dVar = new s6d(context);
            if (context != null) {
                r00Var = null;
            } else {
                r00Var = (r00) this.c;
            }
            Context context2 = (Context) s6dVar.b;
            if (context2 == null) {
                s6dVar.e = r00Var;
            }
            ec3 ec3Var2 = (ec3) this.g;
            s6dVar.c = ec3Var2;
            s6dVar.d = (il7) this.e;
            if (ec3Var2 == null) {
                s6dVar.c = new ec3(context2);
            }
            this.f = new k50(s6dVar);
        } else {
            if (ec3Var == null) {
                z = true;
            } else {
                z = false;
            }
            q4f.p(z);
            if (((il7) this.e) != null) {
                z2 = false;
            }
            q4f.p(z2);
        }
        return new ic3(this);
    }

    public final void c(ifa ifaVar, int i) {
        m41 m41Var = (m41) this.b;
        ifaVar.getClass();
        int ordinal = ((rbd) this.d).ordinal();
        boolean z = true;
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (!m41Var.b) {
                        m41Var.k(',');
                    }
                    m41Var.j();
                    mnd.a((w06) this.c, ifaVar);
                    k(ifaVar.g(i));
                    m41Var.k(':');
                    m41Var.m();
                    return;
                }
                if (i == 0) {
                    this.a = true;
                }
                if (i == 1) {
                    m41Var.k(',');
                    m41Var.m();
                    this.a = false;
                    return;
                }
                return;
            } else if (!m41Var.b) {
                if (i % 2 == 0) {
                    m41Var.k(',');
                    m41Var.j();
                } else {
                    m41Var.k(':');
                    m41Var.m();
                    z = false;
                }
                this.a = z;
                return;
            } else {
                this.a = true;
                m41Var.j();
                return;
            }
        }
        if (!m41Var.b) {
            m41Var.k(',');
        }
        m41Var.j();
    }

    public final void d(int i) {
        if (this.a) {
            k(String.valueOf(i));
        } else {
            ((xk1) ((m41) this.b).c).c(String.valueOf(i));
        }
    }

    public final void e(long j) {
        if (this.a) {
            k(String.valueOf(j));
        } else {
            ((xk1) ((m41) this.b).c).c(String.valueOf(j));
        }
    }

    public final void f(ifa ifaVar, int i, long j) {
        ifaVar.getClass();
        c(ifaVar, i);
        e(j);
    }

    public final void g() {
        ((xk1) ((m41) this.b).c).c("null");
    }

    public final void h(ifa ifaVar, int i, n16 n16Var, Object obj) {
        ifaVar.getClass();
        n16Var.getClass();
        ifaVar.getClass();
        n16Var.getClass();
        c(ifaVar, i);
        if (n16Var.d().c()) {
            j(n16Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(n16Var, obj);
        }
    }

    public final void i(ifa ifaVar, int i, n16 n16Var, Object obj) {
        ifaVar.getClass();
        n16Var.getClass();
        c(ifaVar, i);
        j(n16Var, obj);
    }

    public final void j(defpackage.n16 r5, java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a40.j(n16, java.lang.Object):void");
    }

    public final void k(String str) {
        str.getClass();
        ((m41) this.b).l(str);
    }

    public final void l(ifa ifaVar) {
        ifaVar.getClass();
        m41 m41Var = (m41) this.b;
        m41Var.b = false;
        m41Var.k(((rbd) this.d).b);
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.g;
        for (int i = 0; i < arrayList.size(); i++) {
            ((View) arrayList.get(i)).invalidate();
        }
    }

    public final boolean o(boolean z) {
        if (!this.a) {
            if (((ix2) this.f).h || z) {
                rt7 rt7Var = (rt7) this.e;
                if (rt7Var != null) {
                    rt7Var.n((kx2) this.b, rt7.N);
                }
                Handler handler = (Handler) this.c;
                if (handler != null) {
                    handler.removeCallbacks((be2) this.g);
                }
                this.a = true;
                y54 y54Var = (y54) this.d;
                Intent intent = (Intent) y54Var.c;
                String str = LaunchActivity.C1;
                ((LaunchActivity) y54Var.b).V(intent, true, false, false, null, true, false);
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean p(ifa ifaVar) {
        return false;
    }

    public a40(m41 m41Var, w06 w06Var, rbd rbdVar, a40[] a40VarArr) {
        this.b = m41Var;
        this.c = w06Var;
        this.d = rbdVar;
        this.e = a40VarArr;
        int ordinal = rbdVar.ordinal();
        if (a40VarArr != null) {
            a40 a40Var = a40VarArr[ordinal];
            if (a40Var == null && a40Var == this) {
                return;
            }
            a40VarArr[ordinal] = this;
        }
    }
}
