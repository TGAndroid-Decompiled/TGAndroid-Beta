package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class u50 {
    public boolean a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public u50(Context context, byte b) {
        switch (b) {
            case 2:
                this.b = context;
                this.c = h20.f;
                return;
            default:
                this.d = w50.a;
                this.a = true;
                this.g = a60.H;
                this.b = context;
                return;
        }
    }

    public static void n(x44 x44Var) {
        ?? obj = new Object();
        obj.b = new l03(obj, (byte) 0);
        obj.d = x44Var;
        int i = hwc.w0;
        obj.g = new mg2(obj, (byte) 18);
        obj.f = j03.r(i);
        obj.e = j38.f(i);
        obj.c = new Handler(Looper.myLooper());
        if (!obj.o(false)) {
            ((j38) obj.e).a((l03) obj.b, j38.N);
            ((Handler) obj.c).postDelayed((mg2) obj.g, 1000L);
        }
    }

    public final u50 a(fra fraVar) {
        u50 u50Var;
        u50[] u50VarArr = (u50[]) this.e;
        fraVar.getClass();
        r96 r96Var = (r96) this.c;
        ord b = csf.b(r96Var, fraVar);
        char c = b.a;
        n61 n61Var = (n61) this.b;
        n61Var.k(c);
        n61Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = fraVar.a();
            }
            n61Var.j();
            n61Var.l(str);
            n61Var.k(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        if (((ord) this.d) == b) {
            return this;
        }
        if (u50VarArr != null && (u50Var = u50VarArr[b.ordinal()]) != null) {
            return u50Var;
        }
        return new u50(n61Var, r96Var, b, u50VarArr);
    }

    public final wf3 b() {
        boolean z;
        h20 h20Var;
        Context context = (Context) this.b;
        boolean z2 = true;
        alf.q(!this.a);
        this.a = true;
        if (((b73) this.d) == null) {
            this.d = new b73(new h50[0]);
        }
        g70 g70Var = (g70) this.f;
        sf3 sf3Var = (sf3) this.g;
        if (g70Var == null) {
            if (sf3Var == null) {
                this.g = new sf3(context);
            }
            if (((sye) this.e) == null) {
                this.e = sye.a;
            }
            omd omdVar = new omd(context);
            if (context != null) {
                h20Var = null;
            } else {
                h20Var = (h20) this.c;
            }
            Context context2 = (Context) omdVar.b;
            if (context2 == null) {
                omdVar.e = h20Var;
            }
            sf3 sf3Var2 = (sf3) this.g;
            omdVar.c = sf3Var2;
            omdVar.d = (sye) this.e;
            if (sf3Var2 == null) {
                omdVar.c = new sf3(context2);
            }
            this.f = new g70(omdVar);
        } else {
            if (sf3Var == null) {
                z = true;
            } else {
                z = false;
            }
            alf.q(z);
            if (((sye) this.e) != null) {
                z2 = false;
            }
            alf.q(z2);
        }
        return new wf3(this);
    }

    public final void c(fra fraVar, int i) {
        n61 n61Var = (n61) this.b;
        fraVar.getClass();
        int ordinal = ((ord) this.d).ordinal();
        boolean z = true;
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (!n61Var.b) {
                        n61Var.k(',');
                    }
                    n61Var.j();
                    f3e.a((r96) this.c, fraVar);
                    k(fraVar.g(i));
                    n61Var.k(':');
                    n61Var.n();
                    return;
                }
                if (i == 0) {
                    this.a = true;
                }
                if (i == 1) {
                    n61Var.k(',');
                    n61Var.n();
                    this.a = false;
                    return;
                }
                return;
            } else if (!n61Var.b) {
                if (i % 2 == 0) {
                    n61Var.k(',');
                    n61Var.j();
                } else {
                    n61Var.k(':');
                    n61Var.n();
                    z = false;
                }
                this.a = z;
                return;
            } else {
                this.a = true;
                n61Var.j();
                return;
            }
        }
        if (!n61Var.b) {
            n61Var.k(',');
        }
        n61Var.j();
    }

    public final void d(int i) {
        if (this.a) {
            k(String.valueOf(i));
        } else {
            ((cn1) ((n61) this.b).c).c(String.valueOf(i));
        }
    }

    public final void e(long j) {
        if (this.a) {
            k(String.valueOf(j));
        } else {
            ((cn1) ((n61) this.b).c).c(String.valueOf(j));
        }
    }

    public final void f(fra fraVar, int i, long j) {
        fraVar.getClass();
        c(fraVar, i);
        e(j);
    }

    public final void g() {
        ((cn1) ((n61) this.b).c).c("null");
    }

    public final void h(fra fraVar, int i, ia6 ia6Var, Object obj) {
        fraVar.getClass();
        ia6Var.getClass();
        fraVar.getClass();
        ia6Var.getClass();
        c(fraVar, i);
        if (ia6Var.d().c()) {
            j(ia6Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(ia6Var, obj);
        }
    }

    public final void i(fra fraVar, int i, ia6 ia6Var, Object obj) {
        fraVar.getClass();
        ia6Var.getClass();
        c(fraVar, i);
        j(ia6Var, obj);
    }

    public final void j(defpackage.ia6 r5, java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u50.j(ia6, java.lang.Object):void");
    }

    public final void k(String str) {
        str.getClass();
        ((n61) this.b).l(str);
    }

    public final void l(fra fraVar) {
        fraVar.getClass();
        n61 n61Var = (n61) this.b;
        n61Var.b = false;
        n61Var.k(((ord) this.d).b);
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.g;
        for (int i = 0; i < arrayList.size(); i++) {
            ((View) arrayList.get(i)).invalidate();
        }
    }

    public final boolean o(boolean z) {
        if (!this.a) {
            if (((j03) this.f).h || z) {
                j38 j38Var = (j38) this.e;
                if (j38Var != null) {
                    j38Var.n((l03) this.b, j38.N);
                }
                Handler handler = (Handler) this.c;
                if (handler != null) {
                    handler.removeCallbacks((mg2) this.g);
                }
                this.a = true;
                x44 x44Var = (x44) this.d;
                Intent intent = (Intent) x44Var.c;
                String str = LaunchActivity.J1;
                ((LaunchActivity) x44Var.b).W(intent, true, false, false, null, true, false);
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean p(fra fraVar) {
        return false;
    }

    public u50(n61 n61Var, r96 r96Var, ord ordVar, u50[] u50VarArr) {
        this.b = n61Var;
        this.c = r96Var;
        this.d = ordVar;
        this.e = u50VarArr;
        int ordinal = ordVar.ordinal();
        if (u50VarArr != null) {
            u50 u50Var = u50VarArr[ordinal];
            if (u50Var == null && u50Var == this) {
                return;
            }
            u50VarArr[ordinal] = this;
        }
    }
}
