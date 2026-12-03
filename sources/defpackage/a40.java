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
        obj.b = new lx2(obj, (byte) 0);
        obj.d = y54Var;
        int i = ygc.t0;
        obj.g = new ce2(obj, (byte) 17);
        obj.f = jx2.r(i);
        obj.e = es7.f(i);
        obj.c = new Handler(Looper.myLooper());
        if (!obj.o(false)) {
            ((es7) obj.e).a((lx2) obj.b, es7.N);
            ((Handler) obj.c).postDelayed((ce2) obj.g, 1000L);
        }
    }

    public final a40 a(bea beaVar) {
        a40 a40Var;
        a40[] a40VarArr = (a40[]) this.e;
        beaVar.getClass();
        n06 n06Var = (n06) this.c;
        cad b = z9f.b(n06Var, beaVar);
        char c = b.a;
        m41 m41Var = (m41) this.b;
        m41Var.k(c);
        m41Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = beaVar.a();
            }
            m41Var.j();
            m41Var.l(str);
            m41Var.k(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        if (((cad) this.d) == b) {
            return this;
        }
        if (a40VarArr != null && (a40Var = a40VarArr[b.ordinal()]) != null) {
            return a40Var;
        }
        return new a40(m41Var, n06Var, b, a40VarArr);
    }

    public final jc3 b() {
        boolean z;
        r00 r00Var;
        Context context = (Context) this.b;
        boolean z2 = true;
        v2f.p(!this.a);
        this.a = true;
        if (((p17) this.d) == null) {
            this.d = new p17(new n30[0]);
        }
        k50 k50Var = (k50) this.f;
        fc3 fc3Var = (fc3) this.g;
        if (k50Var == null) {
            if (fc3Var == null) {
                this.g = new fc3(context);
            }
            if (((xk7) this.e) == null) {
                this.e = xk7.b;
            }
            d5d d5dVar = new d5d(context);
            if (context != null) {
                r00Var = null;
            } else {
                r00Var = (r00) this.c;
            }
            Context context2 = (Context) d5dVar.b;
            if (context2 == null) {
                d5dVar.e = r00Var;
            }
            fc3 fc3Var2 = (fc3) this.g;
            d5dVar.c = fc3Var2;
            d5dVar.d = (xk7) this.e;
            if (fc3Var2 == null) {
                d5dVar.c = new fc3(context2);
            }
            this.f = new k50(d5dVar);
        } else {
            if (fc3Var == null) {
                z = true;
            } else {
                z = false;
            }
            v2f.p(z);
            if (((xk7) this.e) != null) {
                z2 = false;
            }
            v2f.p(z2);
        }
        return new jc3(this);
    }

    public final void c(bea beaVar, int i) {
        m41 m41Var = (m41) this.b;
        beaVar.getClass();
        int ordinal = ((cad) this.d).ordinal();
        boolean z = true;
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (!m41Var.b) {
                        m41Var.k(',');
                    }
                    m41Var.j();
                    wld.a((n06) this.c, beaVar);
                    k(beaVar.g(i));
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
            ((yk1) ((m41) this.b).c).c(String.valueOf(i));
        }
    }

    public final void e(long j) {
        if (this.a) {
            k(String.valueOf(j));
        } else {
            ((yk1) ((m41) this.b).c).c(String.valueOf(j));
        }
    }

    public final void f(bea beaVar, int i, long j) {
        beaVar.getClass();
        c(beaVar, i);
        e(j);
    }

    public final void g() {
        ((yk1) ((m41) this.b).c).c("null");
    }

    public final void h(bea beaVar, int i, e16 e16Var, Object obj) {
        beaVar.getClass();
        e16Var.getClass();
        beaVar.getClass();
        e16Var.getClass();
        c(beaVar, i);
        if (e16Var.d().c()) {
            j(e16Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(e16Var, obj);
        }
    }

    public final void i(bea beaVar, int i, e16 e16Var, Object obj) {
        beaVar.getClass();
        e16Var.getClass();
        c(beaVar, i);
        j(e16Var, obj);
    }

    public final void j(defpackage.e16 r5, java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a40.j(e16, java.lang.Object):void");
    }

    public final void k(String str) {
        str.getClass();
        ((m41) this.b).l(str);
    }

    public final void l(bea beaVar) {
        beaVar.getClass();
        m41 m41Var = (m41) this.b;
        m41Var.b = false;
        m41Var.k(((cad) this.d).b);
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.g;
        for (int i = 0; i < arrayList.size(); i++) {
            ((View) arrayList.get(i)).invalidate();
        }
    }

    public final boolean o(boolean z) {
        if (!this.a) {
            if (((jx2) this.f).h || z) {
                es7 es7Var = (es7) this.e;
                if (es7Var != null) {
                    es7Var.n((lx2) this.b, es7.N);
                }
                Handler handler = (Handler) this.c;
                if (handler != null) {
                    handler.removeCallbacks((ce2) this.g);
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

    public final boolean p(bea beaVar) {
        return false;
    }

    public a40(m41 m41Var, n06 n06Var, cad cadVar, a40[] a40VarArr) {
        this.b = m41Var;
        this.c = n06Var;
        this.d = cadVar;
        this.e = a40VarArr;
        int ordinal = cadVar.ordinal();
        if (a40VarArr != null) {
            a40 a40Var = a40VarArr[ordinal];
            if (a40Var == null && a40Var == this) {
                return;
            }
            a40VarArr[ordinal] = this;
        }
    }
}
