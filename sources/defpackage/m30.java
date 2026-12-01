package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class m30 {
    public boolean a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public m30(Context context, byte b) {
        switch (b) {
            case 2:
                this.b = context;
                this.c = d00.f;
                return;
            default:
                this.d = o30.a;
                this.a = true;
                this.g = r30.H;
                this.b = context;
                return;
        }
    }

    public static void n(c54 c54Var) {
        ?? obj = new Object();
        obj.b = new rw2(obj, (byte) 0);
        obj.d = c54Var;
        int i = dgc.t0;
        obj.g = new od2(obj, (byte) 17);
        obj.f = pw2.r(i);
        obj.e = or7.f(i);
        obj.c = new Handler(Looper.myLooper());
        if (!obj.o(false)) {
            ((or7) obj.e).a((rw2) obj.b, or7.N);
            ((Handler) obj.c).postDelayed((od2) obj.g, 1000L);
        }
    }

    public final m30 a(mda mdaVar) {
        m30 m30Var;
        m30[] m30VarArr = (m30[]) this.e;
        mdaVar.getClass();
        rz5 rz5Var = (rz5) this.c;
        e9d b = a9f.b(rz5Var, mdaVar);
        char c = b.a;
        z31 z31Var = (z31) this.b;
        z31Var.k(c);
        z31Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = mdaVar.a();
            }
            z31Var.j();
            z31Var.l(str);
            z31Var.k(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        if (((e9d) this.d) == b) {
            return this;
        }
        if (m30VarArr != null && (m30Var = m30VarArr[b.ordinal()]) != null) {
            return m30Var;
        }
        return new m30(z31Var, rz5Var, b, m30VarArr);
    }

    public final pb3 b() {
        boolean z;
        d00 d00Var;
        Context context = (Context) this.b;
        boolean z2 = true;
        y1f.p(!this.a);
        this.a = true;
        if (((u07) this.d) == null) {
            this.d = new u07(new z20[0]);
        }
        w40 w40Var = (w40) this.f;
        lb3 lb3Var = (lb3) this.g;
        if (w40Var == null) {
            if (lb3Var == null) {
                this.g = new lb3(context);
            }
            if (((dk7) this.e) == null) {
                this.e = dk7.b;
            }
            e4d e4dVar = new e4d(context);
            if (context != null) {
                d00Var = null;
            } else {
                d00Var = (d00) this.c;
            }
            Context context2 = (Context) e4dVar.b;
            if (context2 == null) {
                e4dVar.e = d00Var;
            }
            lb3 lb3Var2 = (lb3) this.g;
            e4dVar.c = lb3Var2;
            e4dVar.d = (dk7) this.e;
            if (lb3Var2 == null) {
                e4dVar.c = new lb3(context2);
            }
            this.f = new w40(e4dVar);
        } else {
            if (lb3Var == null) {
                z = true;
            } else {
                z = false;
            }
            y1f.p(z);
            if (((dk7) this.e) != null) {
                z2 = false;
            }
            y1f.p(z2);
        }
        return new pb3(this);
    }

    public final void c(mda mdaVar, int i) {
        z31 z31Var = (z31) this.b;
        mdaVar.getClass();
        int ordinal = ((e9d) this.d).ordinal();
        boolean z = true;
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (!z31Var.b) {
                        z31Var.k(',');
                    }
                    z31Var.j();
                    xkd.a((rz5) this.c, mdaVar);
                    k(mdaVar.g(i));
                    z31Var.k(':');
                    z31Var.m();
                    return;
                }
                if (i == 0) {
                    this.a = true;
                }
                if (i == 1) {
                    z31Var.k(',');
                    z31Var.m();
                    this.a = false;
                    return;
                }
                return;
            } else if (!z31Var.b) {
                if (i % 2 == 0) {
                    z31Var.k(',');
                    z31Var.j();
                } else {
                    z31Var.k(':');
                    z31Var.m();
                    z = false;
                }
                this.a = z;
                return;
            } else {
                this.a = true;
                z31Var.j();
                return;
            }
        }
        if (!z31Var.b) {
            z31Var.k(',');
        }
        z31Var.j();
    }

    public final void d(int i) {
        if (this.a) {
            k(String.valueOf(i));
        } else {
            ((kk1) ((z31) this.b).c).c(String.valueOf(i));
        }
    }

    public final void e(long j) {
        if (this.a) {
            k(String.valueOf(j));
        } else {
            ((kk1) ((z31) this.b).c).c(String.valueOf(j));
        }
    }

    public final void f(mda mdaVar, int i, long j) {
        mdaVar.getClass();
        c(mdaVar, i);
        e(j);
    }

    public final void g() {
        ((kk1) ((z31) this.b).c).c("null");
    }

    public final void h(mda mdaVar, int i, i06 i06Var, Object obj) {
        mdaVar.getClass();
        i06Var.getClass();
        mdaVar.getClass();
        i06Var.getClass();
        c(mdaVar, i);
        if (i06Var.d().c()) {
            j(i06Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(i06Var, obj);
        }
    }

    public final void i(mda mdaVar, int i, i06 i06Var, Object obj) {
        mdaVar.getClass();
        i06Var.getClass();
        c(mdaVar, i);
        j(i06Var, obj);
    }

    public final void j(defpackage.i06 r5, java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m30.j(i06, java.lang.Object):void");
    }

    public final void k(String str) {
        str.getClass();
        ((z31) this.b).l(str);
    }

    public final void l(mda mdaVar) {
        mdaVar.getClass();
        z31 z31Var = (z31) this.b;
        z31Var.b = false;
        z31Var.k(((e9d) this.d).b);
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.g;
        for (int i = 0; i < arrayList.size(); i++) {
            ((View) arrayList.get(i)).invalidate();
        }
    }

    public final boolean o(boolean z) {
        if (!this.a) {
            if (((pw2) this.f).h || z) {
                or7 or7Var = (or7) this.e;
                if (or7Var != null) {
                    or7Var.n((rw2) this.b, or7.N);
                }
                Handler handler = (Handler) this.c;
                if (handler != null) {
                    handler.removeCallbacks((od2) this.g);
                }
                this.a = true;
                c54 c54Var = (c54) this.d;
                Intent intent = (Intent) c54Var.c;
                String str = LaunchActivity.C1;
                ((LaunchActivity) c54Var.b).V(intent, true, false, false, null, true, false);
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean p(mda mdaVar) {
        return false;
    }

    public m30(z31 z31Var, rz5 rz5Var, e9d e9dVar, m30[] m30VarArr) {
        this.b = z31Var;
        this.c = rz5Var;
        this.d = e9dVar;
        this.e = m30VarArr;
        int ordinal = e9dVar.ordinal();
        if (m30VarArr != null) {
            m30 m30Var = m30VarArr[ordinal];
            if (m30Var == null && m30Var == this) {
                return;
            }
            m30VarArr[ordinal] = this;
        }
    }
}
