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
                this.c = b10.f;
                return;
            default:
                this.d = m40.a;
                this.a = true;
                this.g = q40.H;
                this.b = context;
                return;
        }
    }

    public static void n(u64 u64Var) {
        ?? obj = new Object();
        obj.b = new dy2(obj, (byte) 0);
        obj.d = u64Var;
        int i = dlc.t0;
        obj.g = new pe2(obj, (byte) 17);
        obj.f = by2.r(i);
        obj.e = rv7.f(i);
        obj.c = new Handler(Looper.myLooper());
        if (!obj.o(false)) {
            ((rv7) obj.e).a((dy2) obj.b, rv7.N);
            ((Handler) obj.c).postDelayed((pe2) obj.g, 1000L);
        }
    }

    public final k40 a(oha ohaVar) {
        k40 k40Var;
        k40[] k40VarArr = (k40[]) this.e;
        ohaVar.getClass();
        c36 c36Var = (c36) this.c;
        ked b = pef.b(c36Var, ohaVar);
        char c = b.a;
        w41 w41Var = (w41) this.b;
        w41Var.n(c);
        w41Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = ohaVar.a();
            }
            w41Var.m();
            w41Var.o(str);
            w41Var.n(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        if (((ked) this.d) == b) {
            return this;
        }
        if (k40VarArr != null && (k40Var = k40VarArr[b.ordinal()]) != null) {
            return k40Var;
        }
        return new k40(w41Var, c36Var, b, k40VarArr);
    }

    public final ed3 b() {
        boolean z;
        Context context;
        Context context2 = (Context) this.b;
        boolean z2 = true;
        k7f.p(!this.a);
        this.a = true;
        if (((v37) this.d) == null) {
            this.d = new v37(new w30[0]);
        }
        v50 v50Var = (v50) this.f;
        ad3 ad3Var = (ad3) this.g;
        if (v50Var == null) {
            if (ad3Var == null) {
                this.g = new ad3(context2);
            }
            if (((hn7) this.e) == null) {
                this.e = hn7.b;
            }
            ?? obj = new Object();
            b10 b10Var = null;
            if (context2 != null) {
                context = context2.getApplicationContext();
            } else {
                context = null;
            }
            obj.a = context;
            obj.c = hn7.b;
            if (context2 == null) {
                obj.d = b10.f;
            }
            if (context2 == null) {
                b10Var = (b10) this.c;
            }
            Context context3 = (Context) obj.a;
            if (context3 == null) {
                obj.d = b10Var;
            }
            ad3 ad3Var2 = (ad3) this.g;
            obj.b = ad3Var2;
            obj.c = (hn7) this.e;
            if (ad3Var2 == null) {
                obj.b = new ad3(context3);
            }
            this.f = new v50(obj);
        } else {
            if (ad3Var == null) {
                z = true;
            } else {
                z = false;
            }
            k7f.p(z);
            if (((hn7) this.e) != null) {
                z2 = false;
            }
            k7f.p(z2);
        }
        return new ed3(this);
    }

    public final void c(oha ohaVar, int i) {
        w41 w41Var = (w41) this.b;
        ohaVar.getClass();
        int ordinal = ((ked) this.d).ordinal();
        boolean z = true;
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (!w41Var.b) {
                        w41Var.n(',');
                    }
                    w41Var.m();
                    fqd.a((c36) this.c, ohaVar);
                    k(ohaVar.g(i));
                    w41Var.n(':');
                    w41Var.p();
                    return;
                }
                if (i == 0) {
                    this.a = true;
                }
                if (i == 1) {
                    w41Var.n(',');
                    w41Var.p();
                    this.a = false;
                    return;
                }
                return;
            } else if (!w41Var.b) {
                if (i % 2 == 0) {
                    w41Var.n(',');
                    w41Var.m();
                } else {
                    w41Var.n(':');
                    w41Var.p();
                    z = false;
                }
                this.a = z;
                return;
            } else {
                this.a = true;
                w41Var.m();
                return;
            }
        }
        if (!w41Var.b) {
            w41Var.n(',');
        }
        w41Var.m();
    }

    public final void d(int i) {
        if (this.a) {
            k(String.valueOf(i));
        } else {
            ((il1) ((w41) this.b).c).c(String.valueOf(i));
        }
    }

    public final void e(long j) {
        if (this.a) {
            k(String.valueOf(j));
        } else {
            ((il1) ((w41) this.b).c).c(String.valueOf(j));
        }
    }

    public final void f(oha ohaVar, int i, long j) {
        ohaVar.getClass();
        c(ohaVar, i);
        e(j);
    }

    public final void g() {
        ((il1) ((w41) this.b).c).c("null");
    }

    public final void h(oha ohaVar, int i, t36 t36Var, Object obj) {
        ohaVar.getClass();
        t36Var.getClass();
        ohaVar.getClass();
        t36Var.getClass();
        c(ohaVar, i);
        if (t36Var.d().c()) {
            j(t36Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(t36Var, obj);
        }
    }

    public final void i(oha ohaVar, int i, t36 t36Var, Object obj) {
        ohaVar.getClass();
        t36Var.getClass();
        c(ohaVar, i);
        j(t36Var, obj);
    }

    public final void j(defpackage.t36 r5, java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k40.j(t36, java.lang.Object):void");
    }

    public final void k(String str) {
        str.getClass();
        ((w41) this.b).o(str);
    }

    public final void l(oha ohaVar) {
        ohaVar.getClass();
        w41 w41Var = (w41) this.b;
        w41Var.b = false;
        w41Var.n(((ked) this.d).b);
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.g;
        for (int i = 0; i < arrayList.size(); i++) {
            ((View) arrayList.get(i)).invalidate();
        }
    }

    public final boolean o(boolean z) {
        if (!this.a) {
            if (((by2) this.f).h || z) {
                rv7 rv7Var = (rv7) this.e;
                if (rv7Var != null) {
                    rv7Var.n((dy2) this.b, rv7.N);
                }
                Handler handler = (Handler) this.c;
                if (handler != null) {
                    handler.removeCallbacks((pe2) this.g);
                }
                this.a = true;
                u64 u64Var = (u64) this.d;
                Intent intent = (Intent) u64Var.c;
                String str = LaunchActivity.D1;
                ((LaunchActivity) u64Var.b).V(intent, true, false, false, null, true, false);
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean p(oha ohaVar) {
        return false;
    }

    public k40(w41 w41Var, c36 c36Var, ked kedVar, k40[] k40VarArr) {
        this.b = w41Var;
        this.c = c36Var;
        this.d = kedVar;
        this.e = k40VarArr;
        int ordinal = kedVar.ordinal();
        if (k40VarArr != null) {
            k40 k40Var = k40VarArr[ordinal];
            if (k40Var == null && k40Var == this) {
                return;
            }
            k40VarArr[ordinal] = this;
        }
    }
}
