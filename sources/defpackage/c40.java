package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class c40 {
    public boolean a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public c40(Context context, byte b) {
        switch (b) {
            case 2:
                this.b = context;
                this.c = r00.f;
                return;
            default:
                this.d = e40.a;
                this.a = true;
                this.g = h40.H;
                this.b = context;
                return;
        }
    }

    public static void n(z44 z44Var) {
        ?? obj = new Object();
        obj.b = new tw2(obj, (byte) 0);
        obj.d = z44Var;
        int i = aec.t0;
        obj.g = new rd2(obj, (byte) 17);
        obj.f = rw2.r(i);
        obj.e = op7.f(i);
        obj.c = new Handler(Looper.myLooper());
        if (!obj.o(false)) {
            ((op7) obj.e).a((tw2) obj.b, op7.N);
            ((Handler) obj.c).postDelayed((rd2) obj.g, 1000L);
        }
    }

    public final c40 a(hba hbaVar) {
        c40 c40Var;
        c40[] c40VarArr = (c40[]) this.e;
        hbaVar.getClass();
        my5 my5Var = (my5) this.c;
        u6d b = o6f.b(my5Var, hbaVar);
        char c = b.a;
        n41 n41Var = (n41) this.b;
        n41Var.l(c);
        n41Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = hbaVar.a();
            }
            n41Var.k();
            n41Var.m(str);
            n41Var.l(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        if (((u6d) this.d) == b) {
            return this;
        }
        if (c40VarArr != null && (c40Var = c40VarArr[b.ordinal()]) != null) {
            return c40Var;
        }
        return new c40(n41Var, my5Var, b, c40VarArr);
    }

    public final rb3 b() {
        boolean z;
        r00 r00Var;
        Context context = (Context) this.b;
        boolean z2 = true;
        kze.p(!this.a);
        this.a = true;
        if (((oz6) this.d) == null) {
            this.d = new oz6(new p30[0]);
        }
        m50 m50Var = (m50) this.f;
        nb3 nb3Var = (nb3) this.g;
        if (m50Var == null) {
            if (nb3Var == null) {
                this.g = new nb3(context);
            }
            if (((vi7) this.e) == null) {
                this.e = vi7.b;
            }
            t1d t1dVar = new t1d(context);
            if (context != null) {
                r00Var = null;
            } else {
                r00Var = (r00) this.c;
            }
            Context context2 = (Context) t1dVar.b;
            if (context2 == null) {
                t1dVar.e = r00Var;
            }
            nb3 nb3Var2 = (nb3) this.g;
            t1dVar.c = nb3Var2;
            t1dVar.d = (vi7) this.e;
            if (nb3Var2 == null) {
                t1dVar.c = new nb3(context2);
            }
            this.f = new m50(t1dVar);
        } else {
            if (nb3Var == null) {
                z = true;
            } else {
                z = false;
            }
            kze.p(z);
            if (((vi7) this.e) != null) {
                z2 = false;
            }
            kze.p(z2);
        }
        return new rb3(this);
    }

    public final void c(hba hbaVar, int i) {
        n41 n41Var = (n41) this.b;
        hbaVar.getClass();
        int ordinal = ((u6d) this.d).ordinal();
        boolean z = true;
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (!n41Var.b) {
                        n41Var.l(',');
                    }
                    n41Var.k();
                    nid.a((my5) this.c, hbaVar);
                    k(hbaVar.g(i));
                    n41Var.l(':');
                    n41Var.n();
                    return;
                }
                if (i == 0) {
                    this.a = true;
                }
                if (i == 1) {
                    n41Var.l(',');
                    n41Var.n();
                    this.a = false;
                    return;
                }
                return;
            } else if (!n41Var.b) {
                if (i % 2 == 0) {
                    n41Var.l(',');
                    n41Var.k();
                } else {
                    n41Var.l(':');
                    n41Var.n();
                    z = false;
                }
                this.a = z;
                return;
            } else {
                this.a = true;
                n41Var.k();
                return;
            }
        }
        if (!n41Var.b) {
            n41Var.l(',');
        }
        n41Var.k();
    }

    public final void d(int i) {
        if (this.a) {
            k(String.valueOf(i));
        } else {
            ((wk1) ((n41) this.b).c).c(String.valueOf(i));
        }
    }

    public final void e(long j) {
        if (this.a) {
            k(String.valueOf(j));
        } else {
            ((wk1) ((n41) this.b).c).c(String.valueOf(j));
        }
    }

    public final void f(hba hbaVar, int i, long j) {
        hbaVar.getClass();
        c(hbaVar, i);
        e(j);
    }

    public final void g() {
        ((wk1) ((n41) this.b).c).c("null");
    }

    public final void h(hba hbaVar, int i, dz5 dz5Var, Object obj) {
        hbaVar.getClass();
        dz5Var.getClass();
        hbaVar.getClass();
        dz5Var.getClass();
        c(hbaVar, i);
        if (dz5Var.d().c()) {
            j(dz5Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(dz5Var, obj);
        }
    }

    public final void i(hba hbaVar, int i, dz5 dz5Var, Object obj) {
        hbaVar.getClass();
        dz5Var.getClass();
        c(hbaVar, i);
        j(dz5Var, obj);
    }

    public final void j(defpackage.dz5 r5, java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c40.j(dz5, java.lang.Object):void");
    }

    public final void k(String str) {
        str.getClass();
        ((n41) this.b).m(str);
    }

    public final void l(hba hbaVar) {
        hbaVar.getClass();
        n41 n41Var = (n41) this.b;
        n41Var.b = false;
        n41Var.l(((u6d) this.d).b);
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.g;
        for (int i = 0; i < arrayList.size(); i++) {
            ((View) arrayList.get(i)).invalidate();
        }
    }

    public final boolean o(boolean z) {
        if (!this.a) {
            if (((rw2) this.f).h || z) {
                op7 op7Var = (op7) this.e;
                if (op7Var != null) {
                    op7Var.n((tw2) this.b, op7.N);
                }
                Handler handler = (Handler) this.c;
                if (handler != null) {
                    handler.removeCallbacks((rd2) this.g);
                }
                this.a = true;
                z44 z44Var = (z44) this.d;
                Intent intent = (Intent) z44Var.c;
                String str = LaunchActivity.C1;
                ((LaunchActivity) z44Var.b).V(intent, true, false, false, null, true, false);
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean p(hba hbaVar) {
        return false;
    }

    public c40(n41 n41Var, my5 my5Var, u6d u6dVar, c40[] c40VarArr) {
        this.b = n41Var;
        this.c = my5Var;
        this.d = u6dVar;
        this.e = c40VarArr;
        int ordinal = u6dVar.ordinal();
        if (c40VarArr != null) {
            c40 c40Var = c40VarArr[ordinal];
            if (c40Var == null && c40Var == this) {
                return;
            }
            c40VarArr[ordinal] = this;
        }
    }
}
