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

    public static void n(v44 v44Var) {
        ?? obj = new Object();
        obj.b = new j03(obj, (byte) 0);
        obj.d = v44Var;
        int i = yuc.w0;
        obj.g = new dd2(obj, (byte) 19);
        obj.f = h03.r(i);
        obj.e = v28.f(i);
        obj.c = new Handler(Looper.myLooper());
        if (!obj.o(false)) {
            ((v28) obj.e).a((j03) obj.b, v28.N);
            ((Handler) obj.c).postDelayed((dd2) obj.g, 1000L);
        }
    }

    public final u50 a(fqa fqaVar) {
        u50 u50Var;
        u50[] u50VarArr = (u50[]) this.e;
        fqaVar.getClass();
        o96 o96Var = (o96) this.c;
        fqd b = vqf.b(o96Var, fqaVar);
        char c = b.a;
        l61 l61Var = (l61) this.b;
        l61Var.k(c);
        l61Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = fqaVar.a();
            }
            l61Var.j();
            l61Var.l(str);
            l61Var.k(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        if (((fqd) this.d) == b) {
            return this;
        }
        if (u50VarArr != null && (u50Var = u50VarArr[b.ordinal()]) != null) {
            return u50Var;
        }
        return new u50(l61Var, o96Var, b, u50VarArr);
    }

    public final uf3 b() {
        boolean z;
        h20 h20Var;
        Context context = (Context) this.b;
        boolean z2 = true;
        tjf.q(!this.a);
        this.a = true;
        if (((z63) this.d) == null) {
            this.d = new z63(new h50[0]);
        }
        g70 g70Var = (g70) this.f;
        qf3 qf3Var = (qf3) this.g;
        if (g70Var == null) {
            if (qf3Var == null) {
                this.g = new qf3(context);
            }
            if (((jxe) this.e) == null) {
                this.e = jxe.a;
            }
            fld fldVar = new fld(context);
            if (context != null) {
                h20Var = null;
            } else {
                h20Var = (h20) this.c;
            }
            Context context2 = (Context) fldVar.b;
            if (context2 == null) {
                fldVar.e = h20Var;
            }
            qf3 qf3Var2 = (qf3) this.g;
            fldVar.c = qf3Var2;
            fldVar.d = (jxe) this.e;
            if (qf3Var2 == null) {
                fldVar.c = new qf3(context2);
            }
            this.f = new g70(fldVar);
        } else {
            if (qf3Var == null) {
                z = true;
            } else {
                z = false;
            }
            tjf.q(z);
            if (((jxe) this.e) != null) {
                z2 = false;
            }
            tjf.q(z2);
        }
        return new uf3(this);
    }

    public final void c(fqa fqaVar, int i) {
        l61 l61Var = (l61) this.b;
        fqaVar.getClass();
        int ordinal = ((fqd) this.d).ordinal();
        boolean z = true;
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (!l61Var.b) {
                        l61Var.k(',');
                    }
                    l61Var.j();
                    a2e.a((o96) this.c, fqaVar);
                    k(fqaVar.g(i));
                    l61Var.k(':');
                    l61Var.n();
                    return;
                }
                if (i == 0) {
                    this.a = true;
                }
                if (i == 1) {
                    l61Var.k(',');
                    l61Var.n();
                    this.a = false;
                    return;
                }
                return;
            } else if (!l61Var.b) {
                if (i % 2 == 0) {
                    l61Var.k(',');
                    l61Var.j();
                } else {
                    l61Var.k(':');
                    l61Var.n();
                    z = false;
                }
                this.a = z;
                return;
            } else {
                this.a = true;
                l61Var.j();
                return;
            }
        }
        if (!l61Var.b) {
            l61Var.k(',');
        }
        l61Var.j();
    }

    public final void d(int i) {
        if (this.a) {
            k(String.valueOf(i));
        } else {
            ((an1) ((l61) this.b).c).c(String.valueOf(i));
        }
    }

    public final void e(long j) {
        if (this.a) {
            k(String.valueOf(j));
        } else {
            ((an1) ((l61) this.b).c).c(String.valueOf(j));
        }
    }

    public final void f(fqa fqaVar, int i, long j) {
        fqaVar.getClass();
        c(fqaVar, i);
        e(j);
    }

    public final void g() {
        ((an1) ((l61) this.b).c).c("null");
    }

    public final void h(fqa fqaVar, int i, fa6 fa6Var, Object obj) {
        fqaVar.getClass();
        fa6Var.getClass();
        fqaVar.getClass();
        fa6Var.getClass();
        c(fqaVar, i);
        if (fa6Var.d().c()) {
            j(fa6Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(fa6Var, obj);
        }
    }

    public final void i(fqa fqaVar, int i, fa6 fa6Var, Object obj) {
        fqaVar.getClass();
        fa6Var.getClass();
        c(fqaVar, i);
        j(fa6Var, obj);
    }

    public final void j(defpackage.fa6 r5, java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u50.j(fa6, java.lang.Object):void");
    }

    public final void k(String str) {
        str.getClass();
        ((l61) this.b).l(str);
    }

    public final void l(fqa fqaVar) {
        fqaVar.getClass();
        l61 l61Var = (l61) this.b;
        l61Var.b = false;
        l61Var.k(((fqd) this.d).b);
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.g;
        for (int i = 0; i < arrayList.size(); i++) {
            ((View) arrayList.get(i)).invalidate();
        }
    }

    public final boolean o(boolean z) {
        if (!this.a) {
            if (((h03) this.f).h || z) {
                v28 v28Var = (v28) this.e;
                if (v28Var != null) {
                    v28Var.n((j03) this.b, v28.N);
                }
                Handler handler = (Handler) this.c;
                if (handler != null) {
                    handler.removeCallbacks((dd2) this.g);
                }
                this.a = true;
                v44 v44Var = (v44) this.d;
                Intent intent = (Intent) v44Var.c;
                String str = LaunchActivity.I1;
                ((LaunchActivity) v44Var.b).W(intent, true, false, false, null, true, false);
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean p(fqa fqaVar) {
        return false;
    }

    public u50(l61 l61Var, o96 o96Var, fqd fqdVar, u50[] u50VarArr) {
        this.b = l61Var;
        this.c = o96Var;
        this.d = fqdVar;
        this.e = u50VarArr;
        int ordinal = fqdVar.ordinal();
        if (u50VarArr != null) {
            u50 u50Var = u50VarArr[ordinal];
            if (u50Var == null && u50Var == this) {
                return;
            }
            u50VarArr[ordinal] = this;
        }
    }
}
