package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class u40 {
    public boolean a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public u40(Context context, byte b) {
        switch (b) {
            case 2:
                this.b = context;
                this.c = h10.f;
                return;
            default:
                this.d = w40.a;
                this.a = true;
                this.g = a50.H;
                this.b = context;
                return;
        }
    }

    public static void n(p34 p34Var) {
        ?? obj = new Object();
        obj.b = new iz2(obj, (byte) 0);
        obj.d = p34Var;
        int i = ztc.w0;
        obj.g = new og2(obj, (byte) 16);
        obj.f = gz2.r(i);
        obj.e = v18.f(i);
        obj.c = new Handler(Looper.myLooper());
        if (!obj.o(false)) {
            ((v18) obj.e).a((iz2) obj.b, v18.N);
            ((Handler) obj.c).postDelayed((og2) obj.g, 1000L);
        }
    }

    public final u40 a(opa opaVar) {
        u40 u40Var;
        u40[] u40VarArr = (u40[]) this.e;
        opaVar.getClass();
        j86 j86Var = (j86) this.c;
        zod b = ppf.b(j86Var, opaVar);
        char c = b.a;
        n51 n51Var = (n51) this.b;
        n51Var.l(c);
        n51Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = opaVar.a();
            }
            n51Var.k();
            n51Var.m(str);
            n51Var.l(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        if (((zod) this.d) == b) {
            return this;
        }
        if (u40VarArr != null && (u40Var = u40VarArr[b.ordinal()]) != null) {
            return u40Var;
        }
        return new u40(n51Var, j86Var, b, u40VarArr);
    }

    public final te3 b() {
        boolean z;
        h10 h10Var;
        Context context = (Context) this.b;
        boolean z2 = true;
        nif.q(!this.a);
        this.a = true;
        if (((re3) this.d) == null) {
            this.d = new re3(new g40[0]);
        }
        g60 g60Var = (g60) this.f;
        oe3 oe3Var = (oe3) this.g;
        if (g60Var == null) {
            if (oe3Var == null) {
                this.g = new oe3(context);
            }
            if (((ewe) this.e) == null) {
                this.e = ewe.a;
            }
            zjd zjdVar = new zjd(context);
            if (context != null) {
                h10Var = null;
            } else {
                h10Var = (h10) this.c;
            }
            Context context2 = (Context) zjdVar.b;
            if (context2 == null) {
                zjdVar.e = h10Var;
            }
            oe3 oe3Var2 = (oe3) this.g;
            zjdVar.c = oe3Var2;
            zjdVar.d = (ewe) this.e;
            if (oe3Var2 == null) {
                zjdVar.c = new oe3(context2);
            }
            this.f = new g60(zjdVar);
        } else {
            if (oe3Var == null) {
                z = true;
            } else {
                z = false;
            }
            nif.q(z);
            if (((ewe) this.e) != null) {
                z2 = false;
            }
            nif.q(z2);
        }
        return new te3(this);
    }

    public final void c(opa opaVar, int i) {
        n51 n51Var = (n51) this.b;
        opaVar.getClass();
        int ordinal = ((zod) this.d).ordinal();
        boolean z = true;
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (!n51Var.b) {
                        n51Var.l(',');
                    }
                    n51Var.k();
                    r0e.a((j86) this.c, opaVar);
                    k(opaVar.g(i));
                    n51Var.l(':');
                    n51Var.n();
                    return;
                }
                if (i == 0) {
                    this.a = true;
                }
                if (i == 1) {
                    n51Var.l(',');
                    n51Var.n();
                    this.a = false;
                    return;
                }
                return;
            } else if (!n51Var.b) {
                if (i % 2 == 0) {
                    n51Var.l(',');
                    n51Var.k();
                } else {
                    n51Var.l(':');
                    n51Var.n();
                    z = false;
                }
                this.a = z;
                return;
            } else {
                this.a = true;
                n51Var.k();
                return;
            }
        }
        if (!n51Var.b) {
            n51Var.l(',');
        }
        n51Var.k();
    }

    public final void d(int i) {
        if (this.a) {
            k(String.valueOf(i));
        } else {
            ((em1) ((n51) this.b).c).c(String.valueOf(i));
        }
    }

    public final void e(long j) {
        if (this.a) {
            k(String.valueOf(j));
        } else {
            ((em1) ((n51) this.b).c).c(String.valueOf(j));
        }
    }

    public final void f(opa opaVar, int i, long j) {
        opaVar.getClass();
        c(opaVar, i);
        e(j);
    }

    public final void g() {
        ((em1) ((n51) this.b).c).c("null");
    }

    public final void h(opa opaVar, int i, a96 a96Var, Object obj) {
        opaVar.getClass();
        a96Var.getClass();
        opaVar.getClass();
        a96Var.getClass();
        c(opaVar, i);
        if (a96Var.d().c()) {
            j(a96Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(a96Var, obj);
        }
    }

    public final void i(opa opaVar, int i, a96 a96Var, Object obj) {
        opaVar.getClass();
        a96Var.getClass();
        c(opaVar, i);
        j(a96Var, obj);
    }

    public final void j(defpackage.a96 r5, java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u40.j(a96, java.lang.Object):void");
    }

    public final void k(String str) {
        str.getClass();
        ((n51) this.b).m(str);
    }

    public final void l(opa opaVar) {
        opaVar.getClass();
        n51 n51Var = (n51) this.b;
        n51Var.b = false;
        n51Var.l(((zod) this.d).b);
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.g;
        for (int i = 0; i < arrayList.size(); i++) {
            ((View) arrayList.get(i)).invalidate();
        }
    }

    public final boolean o(boolean z) {
        if (!this.a) {
            if (((gz2) this.f).h || z) {
                v18 v18Var = (v18) this.e;
                if (v18Var != null) {
                    v18Var.n((iz2) this.b, v18.N);
                }
                Handler handler = (Handler) this.c;
                if (handler != null) {
                    handler.removeCallbacks((og2) this.g);
                }
                this.a = true;
                p34 p34Var = (p34) this.d;
                Intent intent = (Intent) p34Var.c;
                String str = LaunchActivity.G1;
                ((LaunchActivity) p34Var.b).V(intent, true, false, false, null, true, false);
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean p(opa opaVar) {
        return false;
    }

    public u40(n51 n51Var, j86 j86Var, zod zodVar, u40[] u40VarArr) {
        this.b = n51Var;
        this.c = j86Var;
        this.d = zodVar;
        this.e = u40VarArr;
        int ordinal = zodVar.ordinal();
        if (u40VarArr != null) {
            u40 u40Var = u40VarArr[ordinal];
            if (u40Var == null && u40Var == this) {
                return;
            }
            u40VarArr[ordinal] = this;
        }
    }
}
