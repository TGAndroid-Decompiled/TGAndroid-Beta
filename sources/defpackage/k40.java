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

    public static void n(s64 s64Var) {
        ?? obj = new Object();
        obj.b = new dy2(obj, (byte) 0);
        obj.d = s64Var;
        int i = wkc.t0;
        obj.g = new pe2(obj, (byte) 17);
        obj.f = by2.r(i);
        obj.e = ov7.f(i);
        obj.c = new Handler(Looper.myLooper());
        if (!obj.o(false)) {
            ((ov7) obj.e).a((dy2) obj.b, ov7.N);
            ((Handler) obj.c).postDelayed((pe2) obj.g, 1000L);
        }
    }

    public final k40 a(lha lhaVar) {
        k40 k40Var;
        k40[] k40VarArr = (k40[]) this.e;
        lhaVar.getClass();
        a36 a36Var = (a36) this.c;
        bed b = fef.b(a36Var, lhaVar);
        char c = b.a;
        w41 w41Var = (w41) this.b;
        w41Var.n(c);
        w41Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = lhaVar.a();
            }
            w41Var.m();
            w41Var.o(str);
            w41Var.n(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        if (((bed) this.d) == b) {
            return this;
        }
        if (k40VarArr != null && (k40Var = k40VarArr[b.ordinal()]) != null) {
            return k40Var;
        }
        return new k40(w41Var, a36Var, b, k40VarArr);
    }

    public final ed3 b() {
        boolean z;
        Context context;
        Context context2 = (Context) this.b;
        boolean z2 = true;
        a7f.p(!this.a);
        this.a = true;
        if (((s37) this.d) == null) {
            this.d = new s37(new w30[0]);
        }
        v50 v50Var = (v50) this.f;
        ad3 ad3Var = (ad3) this.g;
        if (v50Var == null) {
            if (ad3Var == null) {
                this.g = new ad3(context2);
            }
            if (((en7) this.e) == null) {
                this.e = en7.b;
            }
            ?? obj = new Object();
            b10 b10Var = null;
            if (context2 != null) {
                context = context2.getApplicationContext();
            } else {
                context = null;
            }
            obj.a = context;
            obj.c = en7.b;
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
            obj.c = (en7) this.e;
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
            a7f.p(z);
            if (((en7) this.e) != null) {
                z2 = false;
            }
            a7f.p(z2);
        }
        return new ed3(this);
    }

    public final void c(lha lhaVar, int i) {
        w41 w41Var = (w41) this.b;
        lhaVar.getClass();
        int ordinal = ((bed) this.d).ordinal();
        boolean z = true;
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (!w41Var.b) {
                        w41Var.n(',');
                    }
                    w41Var.m();
                    vpd.a((a36) this.c, lhaVar);
                    k(lhaVar.g(i));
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

    public final void f(lha lhaVar, int i, long j) {
        lhaVar.getClass();
        c(lhaVar, i);
        e(j);
    }

    public final void g() {
        ((il1) ((w41) this.b).c).c("null");
    }

    public final void h(lha lhaVar, int i, r36 r36Var, Object obj) {
        lhaVar.getClass();
        r36Var.getClass();
        lhaVar.getClass();
        r36Var.getClass();
        c(lhaVar, i);
        if (r36Var.d().c()) {
            j(r36Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(r36Var, obj);
        }
    }

    public final void i(lha lhaVar, int i, r36 r36Var, Object obj) {
        lhaVar.getClass();
        r36Var.getClass();
        c(lhaVar, i);
        j(r36Var, obj);
    }

    public final void j(defpackage.r36 r5, java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k40.j(r36, java.lang.Object):void");
    }

    public final void k(String str) {
        str.getClass();
        ((w41) this.b).o(str);
    }

    public final void l(lha lhaVar) {
        lhaVar.getClass();
        w41 w41Var = (w41) this.b;
        w41Var.b = false;
        w41Var.n(((bed) this.d).b);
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
                ov7 ov7Var = (ov7) this.e;
                if (ov7Var != null) {
                    ov7Var.n((dy2) this.b, ov7.N);
                }
                Handler handler = (Handler) this.c;
                if (handler != null) {
                    handler.removeCallbacks((pe2) this.g);
                }
                this.a = true;
                s64 s64Var = (s64) this.d;
                Intent intent = (Intent) s64Var.c;
                String str = LaunchActivity.D1;
                ((LaunchActivity) s64Var.b).V(intent, true, false, false, null, true, false);
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean p(lha lhaVar) {
        return false;
    }

    public k40(w41 w41Var, a36 a36Var, bed bedVar, k40[] k40VarArr) {
        this.b = w41Var;
        this.c = a36Var;
        this.d = bedVar;
        this.e = k40VarArr;
        int ordinal = bedVar.ordinal();
        if (k40VarArr != null) {
            k40 k40Var = k40VarArr[ordinal];
            if (k40Var == null && k40Var == this) {
                return;
            }
            k40VarArr[ordinal] = this;
        }
    }
}
