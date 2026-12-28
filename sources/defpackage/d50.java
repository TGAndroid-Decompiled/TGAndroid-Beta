package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class d50 {
    public boolean a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public d50(Context context, byte b) {
        switch (b) {
            case 2:
                this.b = context;
                this.c = q10.f;
                return;
            default:
                this.d = f50.a;
                this.a = true;
                this.g = j50.H;
                this.b = context;
                return;
        }
    }

    public static void n(ix3 ix3Var) {
        ?? obj = new Object();
        obj.b = new jx2(obj, (byte) 0);
        obj.d = ix3Var;
        int i = b6f.w0;
        obj.g = new va2(obj, (byte) 19);
        obj.f = hx2.r(i);
        obj.e = yv7.f(i);
        obj.c = new Handler(Looper.myLooper());
        if (!obj.o(false)) {
            ((yv7) obj.e).a((jx2) obj.b, yv7.N);
            ((Handler) obj.c).postDelayed((va2) obj.g, 1000L);
        }
    }

    public final d50 a(uga ugaVar) {
        d50 d50Var;
        d50[] d50VarArr = (d50[]) this.e;
        ugaVar.getClass();
        m36 m36Var = (m36) this.c;
        d1g b = u2i.b(m36Var, ugaVar);
        char c = b.a;
        e51 e51Var = (e51) this.b;
        e51Var.m(c);
        e51Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = ugaVar.a();
            }
            e51Var.l();
            e51Var.o(str);
            e51Var.m(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        if (((d1g) this.d) == b) {
            return this;
        }
        if (d50VarArr != null && (d50Var = d50VarArr[b.ordinal()]) != null) {
            return d50Var;
        }
        return new d50(e51Var, m36Var, b, d50VarArr);
    }

    public final rc3 b() {
        boolean z;
        q10 q10Var;
        Context context = (Context) this.b;
        boolean z2 = true;
        evh.q(!this.a);
        this.a = true;
        if (((bl2) this.d) == null) {
            this.d = new bl2(new q40[0]);
        }
        p60 p60Var = (p60) this.f;
        nc3 nc3Var = (nc3) this.g;
        if (p60Var == null) {
            if (nc3Var == null) {
                this.g = new nc3(context);
            }
            if (((g8h) this.e) == null) {
                this.e = g8h.a;
            }
            ewf ewfVar = new ewf(context);
            if (context != null) {
                q10Var = null;
            } else {
                q10Var = (q10) this.c;
            }
            Context context2 = (Context) ewfVar.b;
            if (context2 == null) {
                ewfVar.e = q10Var;
            }
            nc3 nc3Var2 = (nc3) this.g;
            ewfVar.c = nc3Var2;
            ewfVar.d = (g8h) this.e;
            if (nc3Var2 == null) {
                ewfVar.c = new nc3(context2);
            }
            this.f = new p60(ewfVar);
        } else {
            if (nc3Var == null) {
                z = true;
            } else {
                z = false;
            }
            evh.q(z);
            if (((g8h) this.e) != null) {
                z2 = false;
            }
            evh.q(z2);
        }
        return new rc3(this);
    }

    public final void c(uga ugaVar, int i) {
        e51 e51Var = (e51) this.b;
        ugaVar.getClass();
        int ordinal = ((d1g) this.d).ordinal();
        boolean z = true;
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (!e51Var.b) {
                        e51Var.m(',');
                    }
                    e51Var.l();
                    zcg.a((m36) this.c, ugaVar);
                    k(ugaVar.g(i));
                    e51Var.m(':');
                    e51Var.q();
                    return;
                }
                if (i == 0) {
                    this.a = true;
                }
                if (i == 1) {
                    e51Var.m(',');
                    e51Var.q();
                    this.a = false;
                    return;
                }
                return;
            } else if (!e51Var.b) {
                if (i % 2 == 0) {
                    e51Var.m(',');
                    e51Var.l();
                } else {
                    e51Var.m(':');
                    e51Var.q();
                    z = false;
                }
                this.a = z;
                return;
            } else {
                this.a = true;
                e51Var.l();
                return;
            }
        }
        if (!e51Var.b) {
            e51Var.m(',');
        }
        e51Var.l();
    }

    public final void d(int i) {
        if (this.a) {
            k(String.valueOf(i));
        } else {
            ((ll1) ((e51) this.b).c).c(String.valueOf(i));
        }
    }

    public final void e(long j) {
        if (this.a) {
            k(String.valueOf(j));
        } else {
            ((ll1) ((e51) this.b).c).c(String.valueOf(j));
        }
    }

    public final void f(uga ugaVar, int i, long j) {
        ugaVar.getClass();
        c(ugaVar, i);
        e(j);
    }

    public final void g() {
        ((ll1) ((e51) this.b).c).c("null");
    }

    public final void h(uga ugaVar, int i, d46 d46Var, Object obj) {
        ugaVar.getClass();
        d46Var.getClass();
        ugaVar.getClass();
        d46Var.getClass();
        c(ugaVar, i);
        if (d46Var.d().c()) {
            j(d46Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(d46Var, obj);
        }
    }

    public final void i(uga ugaVar, int i, d46 d46Var, Object obj) {
        ugaVar.getClass();
        d46Var.getClass();
        c(ugaVar, i);
        j(d46Var, obj);
    }

    public final void j(defpackage.d46 r5, java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d50.j(d46, java.lang.Object):void");
    }

    public final void k(String str) {
        str.getClass();
        ((e51) this.b).o(str);
    }

    public final void l(uga ugaVar) {
        ugaVar.getClass();
        e51 e51Var = (e51) this.b;
        e51Var.b = false;
        e51Var.m(((d1g) this.d).b);
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.g;
        for (int i = 0; i < arrayList.size(); i++) {
            ((View) arrayList.get(i)).invalidate();
        }
    }

    public final boolean o(boolean z) {
        if (!this.a) {
            if (((hx2) this.f).h || z) {
                yv7 yv7Var = (yv7) this.e;
                if (yv7Var != null) {
                    yv7Var.n((jx2) this.b, yv7.N);
                }
                Handler handler = (Handler) this.c;
                if (handler != null) {
                    handler.removeCallbacks((va2) this.g);
                }
                this.a = true;
                ix3 ix3Var = (ix3) this.d;
                Intent intent = (Intent) ix3Var.c;
                String str = LaunchActivity.I1;
                ((LaunchActivity) ix3Var.b).W(intent, true, false, false, null, true, false);
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean p(uga ugaVar) {
        return false;
    }

    public d50(e51 e51Var, m36 m36Var, d1g d1gVar, d50[] d50VarArr) {
        this.b = e51Var;
        this.c = m36Var;
        this.d = d1gVar;
        this.e = d50VarArr;
        int ordinal = d1gVar.ordinal();
        if (d50VarArr != null) {
            d50 d50Var = d50VarArr[ordinal];
            if (d50Var == null && d50Var == this) {
                return;
            }
            d50VarArr[ordinal] = this;
        }
    }
}
