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
                this.c = a10.f;
                return;
            default:
                this.d = m40.a;
                this.a = true;
                this.g = p40.H;
                this.b = context;
                return;
        }
    }

    public static void n(e64 e64Var) {
        ?? obj = new Object();
        obj.b = new rx2(obj, (byte) 0);
        obj.d = e64Var;
        int i = djc.t0;
        obj.g = new je2(obj, (byte) 17);
        obj.f = px2.r(i);
        obj.e = ru7.f(i);
        obj.c = new Handler(Looper.myLooper());
        if (!obj.o(false)) {
            ((ru7) obj.e).a((rx2) obj.b, ru7.N);
            ((Handler) obj.c).postDelayed((je2) obj.g, 1000L);
        }
    }

    public final k40 a(gga ggaVar) {
        k40 k40Var;
        k40[] k40VarArr = (k40[]) this.e;
        ggaVar.getClass();
        e26 e26Var = (e26) this.c;
        icd b = mcf.b(e26Var, ggaVar);
        char c = b.a;
        w41 w41Var = (w41) this.b;
        w41Var.k(c);
        w41Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = ggaVar.a();
            }
            w41Var.j();
            w41Var.l(str);
            w41Var.k(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        if (((icd) this.d) == b) {
            return this;
        }
        if (k40VarArr != null && (k40Var = k40VarArr[b.ordinal()]) != null) {
            return k40Var;
        }
        return new k40(w41Var, e26Var, b, k40VarArr);
    }

    public final qc3 b() {
        boolean z;
        Context context;
        Context context2 = (Context) this.b;
        boolean z2 = true;
        g5f.p(!this.a);
        this.a = true;
        if (((x27) this.d) == null) {
            this.d = new x27(new w30[0]);
        }
        u50 u50Var = (u50) this.f;
        mc3 mc3Var = (mc3) this.g;
        if (u50Var == null) {
            if (mc3Var == null) {
                this.g = new mc3(context2);
            }
            if (((hm7) this.e) == null) {
                this.e = hm7.b;
            }
            ?? obj = new Object();
            a10 a10Var = null;
            if (context2 != null) {
                context = context2.getApplicationContext();
            } else {
                context = null;
            }
            obj.a = context;
            obj.c = hm7.b;
            if (context2 == null) {
                obj.d = a10.f;
            }
            if (context2 == null) {
                a10Var = (a10) this.c;
            }
            Context context3 = (Context) obj.a;
            if (context3 == null) {
                obj.d = a10Var;
            }
            mc3 mc3Var2 = (mc3) this.g;
            obj.b = mc3Var2;
            obj.c = (hm7) this.e;
            if (mc3Var2 == null) {
                obj.b = new mc3(context3);
            }
            this.f = new u50(obj);
        } else {
            if (mc3Var == null) {
                z = true;
            } else {
                z = false;
            }
            g5f.p(z);
            if (((hm7) this.e) != null) {
                z2 = false;
            }
            g5f.p(z2);
        }
        return new qc3(this);
    }

    public final void c(gga ggaVar, int i) {
        w41 w41Var = (w41) this.b;
        ggaVar.getClass();
        int ordinal = ((icd) this.d).ordinal();
        boolean z = true;
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (!w41Var.b) {
                        w41Var.k(',');
                    }
                    w41Var.j();
                    dod.a((e26) this.c, ggaVar);
                    k(ggaVar.g(i));
                    w41Var.k(':');
                    w41Var.m();
                    return;
                }
                if (i == 0) {
                    this.a = true;
                }
                if (i == 1) {
                    w41Var.k(',');
                    w41Var.m();
                    this.a = false;
                    return;
                }
                return;
            } else if (!w41Var.b) {
                if (i % 2 == 0) {
                    w41Var.k(',');
                    w41Var.j();
                } else {
                    w41Var.k(':');
                    w41Var.m();
                    z = false;
                }
                this.a = z;
                return;
            } else {
                this.a = true;
                w41Var.j();
                return;
            }
        }
        if (!w41Var.b) {
            w41Var.k(',');
        }
        w41Var.j();
    }

    public final void d(int i) {
        if (this.a) {
            k(String.valueOf(i));
        } else {
            ((fl1) ((w41) this.b).c).c(String.valueOf(i));
        }
    }

    public final void e(long j) {
        if (this.a) {
            k(String.valueOf(j));
        } else {
            ((fl1) ((w41) this.b).c).c(String.valueOf(j));
        }
    }

    public final void f(gga ggaVar, int i, long j) {
        ggaVar.getClass();
        c(ggaVar, i);
        e(j);
    }

    public final void g() {
        ((fl1) ((w41) this.b).c).c("null");
    }

    public final void h(gga ggaVar, int i, v26 v26Var, Object obj) {
        ggaVar.getClass();
        v26Var.getClass();
        ggaVar.getClass();
        v26Var.getClass();
        c(ggaVar, i);
        if (v26Var.d().c()) {
            j(v26Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(v26Var, obj);
        }
    }

    public final void i(gga ggaVar, int i, v26 v26Var, Object obj) {
        ggaVar.getClass();
        v26Var.getClass();
        c(ggaVar, i);
        j(v26Var, obj);
    }

    public final void j(defpackage.v26 r5, java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k40.j(v26, java.lang.Object):void");
    }

    public final void k(String str) {
        str.getClass();
        ((w41) this.b).l(str);
    }

    public final void l(gga ggaVar) {
        ggaVar.getClass();
        w41 w41Var = (w41) this.b;
        w41Var.b = false;
        w41Var.k(((icd) this.d).b);
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.g;
        for (int i = 0; i < arrayList.size(); i++) {
            ((View) arrayList.get(i)).invalidate();
        }
    }

    public final boolean o(boolean z) {
        if (!this.a) {
            if (((px2) this.f).h || z) {
                ru7 ru7Var = (ru7) this.e;
                if (ru7Var != null) {
                    ru7Var.n((rx2) this.b, ru7.N);
                }
                Handler handler = (Handler) this.c;
                if (handler != null) {
                    handler.removeCallbacks((je2) this.g);
                }
                this.a = true;
                e64 e64Var = (e64) this.d;
                Intent intent = (Intent) e64Var.c;
                String str = LaunchActivity.D1;
                ((LaunchActivity) e64Var.b).V(intent, true, false, false, null, true, false);
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean p(gga ggaVar) {
        return false;
    }

    public k40(w41 w41Var, e26 e26Var, icd icdVar, k40[] k40VarArr) {
        this.b = w41Var;
        this.c = e26Var;
        this.d = icdVar;
        this.e = k40VarArr;
        int ordinal = icdVar.ordinal();
        if (k40VarArr != null) {
            k40 k40Var = k40VarArr[ordinal];
            if (k40Var == null && k40Var == this) {
                return;
            }
            k40VarArr[ordinal] = this;
        }
    }
}
