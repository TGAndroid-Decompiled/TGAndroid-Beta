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
        int i = yfc.t0;
        obj.g = new od2(obj, (byte) 17);
        obj.f = pw2.r(i);
        obj.e = kr7.f(i);
        obj.c = new Handler(Looper.myLooper());
        if (!obj.o(false)) {
            ((kr7) obj.e).a((rw2) obj.b, kr7.N);
            ((Handler) obj.c).postDelayed((od2) obj.g, 1000L);
        }
    }

    public final m30 a(ida idaVar) {
        m30 m30Var;
        m30[] m30VarArr = (m30[]) this.e;
        idaVar.getClass();
        rz5 rz5Var = (rz5) this.c;
        a9d b = w8f.b(rz5Var, idaVar);
        char c = b.a;
        z31 z31Var = (z31) this.b;
        z31Var.k(c);
        z31Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = idaVar.a();
            }
            z31Var.j();
            z31Var.l(str);
            z31Var.k(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        if (((a9d) this.d) == b) {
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
        u1f.p(!this.a);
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
            if (((ck7) this.e) == null) {
                this.e = ck7.b;
            }
            a4d a4dVar = new a4d(context);
            if (context != null) {
                d00Var = null;
            } else {
                d00Var = (d00) this.c;
            }
            Context context2 = (Context) a4dVar.b;
            if (context2 == null) {
                a4dVar.e = d00Var;
            }
            lb3 lb3Var2 = (lb3) this.g;
            a4dVar.c = lb3Var2;
            a4dVar.d = (ck7) this.e;
            if (lb3Var2 == null) {
                a4dVar.c = new lb3(context2);
            }
            this.f = new w40(a4dVar);
        } else {
            if (lb3Var == null) {
                z = true;
            } else {
                z = false;
            }
            u1f.p(z);
            if (((ck7) this.e) != null) {
                z2 = false;
            }
            u1f.p(z2);
        }
        return new pb3(this);
    }

    public final void c(ida idaVar, int i) {
        z31 z31Var = (z31) this.b;
        idaVar.getClass();
        int ordinal = ((a9d) this.d).ordinal();
        boolean z = true;
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (!z31Var.b) {
                        z31Var.k(',');
                    }
                    z31Var.j();
                    tkd.a((rz5) this.c, idaVar);
                    k(idaVar.g(i));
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

    public final void f(ida idaVar, int i, long j) {
        idaVar.getClass();
        c(idaVar, i);
        e(j);
    }

    public final void g() {
        ((kk1) ((z31) this.b).c).c("null");
    }

    public final void h(ida idaVar, int i, i06 i06Var, Object obj) {
        idaVar.getClass();
        i06Var.getClass();
        idaVar.getClass();
        i06Var.getClass();
        c(idaVar, i);
        if (i06Var.d().c()) {
            j(i06Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(i06Var, obj);
        }
    }

    public final void i(ida idaVar, int i, i06 i06Var, Object obj) {
        idaVar.getClass();
        i06Var.getClass();
        c(idaVar, i);
        j(i06Var, obj);
    }

    public final void j(defpackage.i06 r5, java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m30.j(i06, java.lang.Object):void");
    }

    public final void k(String str) {
        str.getClass();
        ((z31) this.b).l(str);
    }

    public final void l(ida idaVar) {
        idaVar.getClass();
        z31 z31Var = (z31) this.b;
        z31Var.b = false;
        z31Var.k(((a9d) this.d).b);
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
                kr7 kr7Var = (kr7) this.e;
                if (kr7Var != null) {
                    kr7Var.n((rw2) this.b, kr7.N);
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

    public final boolean p(ida idaVar) {
        return false;
    }

    public m30(z31 z31Var, rz5 rz5Var, a9d a9dVar, m30[] m30VarArr) {
        this.b = z31Var;
        this.c = rz5Var;
        this.d = a9dVar;
        this.e = m30VarArr;
        int ordinal = a9dVar.ordinal();
        if (m30VarArr != null) {
            m30 m30Var = m30VarArr[ordinal];
            if (m30Var == null && m30Var == this) {
                return;
            }
            m30VarArr[ordinal] = this;
        }
    }
}
