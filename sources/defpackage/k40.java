package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class k40 {
    public boolean a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public k40(Context context, byte b) {
        switch (b) {
            case 2:
                this.b = context;
                this.c = c10.f;
                return;
            default:
                this.d = m40.a;
                this.a = true;
                this.g = q40.H;
                this.b = context;
                return;
        }
    }

    public static void n(t64 t64Var) {
        ?? obj = new Object();
        obj.b = new ay2(obj, (byte) 0);
        obj.d = t64Var;
        int i = znc.t0;
        obj.g = new pe2(obj, (byte) 17);
        obj.f = yx2.r(i);
        obj.e = xw7.f(i);
        obj.c = new Handler(Looper.myLooper());
        if (!obj.o(false)) {
            ((xw7) obj.e).a((ay2) obj.b, xw7.N);
            ((Handler) obj.c).postDelayed((pe2) obj.g, 1000L);
        }
    }

    public final k40 a(nja njaVar) {
        k40 k40Var;
        k40[] k40VarArr = (k40[]) this.e;
        njaVar.getClass();
        q36 q36Var = (q36) this.c;
        yhd b = zhf.b(q36Var, njaVar);
        char c = b.a;
        t41 t41Var = (t41) this.b;
        t41Var.k(c);
        t41Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = njaVar.a();
            }
            t41Var.j();
            t41Var.l(str);
            t41Var.k(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        if (((yhd) this.d) == b) {
            return this;
        }
        if (k40VarArr != null && (k40Var = k40VarArr[b.ordinal()]) != null) {
            return k40Var;
        }
        return new k40(t41Var, q36Var, b, k40VarArr);
    }

    public final zc3 b() {
        boolean z;
        Context context;
        Context context2 = (Context) this.b;
        boolean z2 = true;
        vaf.p(!this.a);
        this.a = true;
        if (((b57) this.d) == null) {
            this.d = new b57(new w30[0]);
        }
        v50 v50Var = (v50) this.f;
        vc3 vc3Var = (vc3) this.g;
        if (v50Var == null) {
            if (vc3Var == null) {
                this.g = new vc3(context2);
            }
            if (((mo7) this.e) == null) {
                this.e = mo7.b;
            }
            ?? obj = new Object();
            c10 c10Var = null;
            if (context2 != null) {
                context = context2.getApplicationContext();
            } else {
                context = null;
            }
            obj.a = context;
            obj.c = mo7.b;
            if (context2 == null) {
                obj.d = c10.f;
            }
            if (context2 == null) {
                c10Var = (c10) this.c;
            }
            Context context3 = (Context) obj.a;
            if (context3 == null) {
                obj.d = c10Var;
            }
            vc3 vc3Var2 = (vc3) this.g;
            obj.b = vc3Var2;
            obj.c = (mo7) this.e;
            if (vc3Var2 == null) {
                obj.b = new vc3(context3);
            }
            this.f = new v50(obj);
        } else {
            if (vc3Var == null) {
                z = true;
            } else {
                z = false;
            }
            vaf.p(z);
            if (((mo7) this.e) != null) {
                z2 = false;
            }
            vaf.p(z2);
        }
        return new zc3(this);
    }

    public final void c(nja njaVar, int i) {
        t41 t41Var = (t41) this.b;
        njaVar.getClass();
        int ordinal = ((yhd) this.d).ordinal();
        boolean z = true;
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (!t41Var.b) {
                        t41Var.k(',');
                    }
                    t41Var.j();
                    qtd.a((q36) this.c, njaVar);
                    k(njaVar.g(i));
                    t41Var.k(':');
                    t41Var.m();
                    return;
                }
                if (i == 0) {
                    this.a = true;
                }
                if (i == 1) {
                    t41Var.k(',');
                    t41Var.m();
                    this.a = false;
                    return;
                }
                return;
            } else if (!t41Var.b) {
                if (i % 2 == 0) {
                    t41Var.k(',');
                    t41Var.j();
                } else {
                    t41Var.k(':');
                    t41Var.m();
                    z = false;
                }
                this.a = z;
                return;
            } else {
                this.a = true;
                t41Var.j();
                return;
            }
        }
        if (!t41Var.b) {
            t41Var.k(',');
        }
        t41Var.j();
    }

    public final void d(int i) {
        if (this.a) {
            k(String.valueOf(i));
        } else {
            ((fl1) ((t41) this.b).c).c(String.valueOf(i));
        }
    }

    public final void e(long j) {
        if (this.a) {
            k(String.valueOf(j));
        } else {
            ((fl1) ((t41) this.b).c).c(String.valueOf(j));
        }
    }

    public final void f(nja njaVar, int i, long j) {
        njaVar.getClass();
        c(njaVar, i);
        e(j);
    }

    public final void g() {
        ((fl1) ((t41) this.b).c).c("null");
    }

    public final void h(nja njaVar, int i, h46 h46Var, Object obj) {
        njaVar.getClass();
        h46Var.getClass();
        njaVar.getClass();
        h46Var.getClass();
        c(njaVar, i);
        if (h46Var.d().c()) {
            j(h46Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(h46Var, obj);
        }
    }

    public final void i(nja njaVar, int i, h46 h46Var, Object obj) {
        njaVar.getClass();
        h46Var.getClass();
        c(njaVar, i);
        j(h46Var, obj);
    }

    public final void j(defpackage.h46 r5, java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k40.j(h46, java.lang.Object):void");
    }

    public final void k(String str) {
        str.getClass();
        ((t41) this.b).l(str);
    }

    public final void l(nja njaVar) {
        njaVar.getClass();
        t41 t41Var = (t41) this.b;
        t41Var.b = false;
        t41Var.k(((yhd) this.d).b);
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.g;
        for (int i = 0; i < arrayList.size(); i++) {
            ((View) arrayList.get(i)).invalidate();
        }
    }

    public final boolean o(boolean z) {
        if (!this.a) {
            if (((yx2) this.f).h || z) {
                xw7 xw7Var = (xw7) this.e;
                if (xw7Var != null) {
                    xw7Var.n((ay2) this.b, xw7.N);
                }
                Handler handler = (Handler) this.c;
                if (handler != null) {
                    handler.removeCallbacks((pe2) this.g);
                }
                this.a = true;
                t64 t64Var = (t64) this.d;
                Intent intent = (Intent) t64Var.c;
                String str = LaunchActivity.G1;
                ((LaunchActivity) t64Var.b).W(intent, true, false, false, null, true, false);
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean p(nja njaVar) {
        return false;
    }

    public k40(t41 t41Var, q36 q36Var, yhd yhdVar, k40[] k40VarArr) {
        this.b = t41Var;
        this.c = q36Var;
        this.d = yhdVar;
        this.e = k40VarArr;
        int ordinal = yhdVar.ordinal();
        if (k40VarArr != null) {
            k40 k40Var = k40VarArr[ordinal];
            if (k40Var == null && k40Var == this) {
                return;
            }
            k40VarArr[ordinal] = this;
        }
    }
}
