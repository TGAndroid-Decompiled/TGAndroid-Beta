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
                this.g = p40.H;
                this.b = context;
                return;
        }
    }

    public static void n(g64 g64Var) {
        ?? obj = new Object();
        obj.b = new ux2(obj, (byte) 0);
        obj.d = g64Var;
        int i = njc.t0;
        obj.g = new ab2(obj, (byte) 19);
        obj.f = sx2.r(i);
        obj.e = dv7.f(i);
        obj.c = new Handler(Looper.myLooper());
        if (!obj.o(false)) {
            ((dv7) obj.e).a((ux2) obj.b, dv7.N);
            ((Handler) obj.c).postDelayed((ab2) obj.g, 1000L);
        }
    }

    public final k40 a(oga ogaVar) {
        k40 k40Var;
        k40[] k40VarArr = (k40[]) this.e;
        ogaVar.getClass();
        g26 g26Var = (g26) this.c;
        qcd b = ucf.b(g26Var, ogaVar);
        char c = b.a;
        w41 w41Var = (w41) this.b;
        w41Var.l(c);
        w41Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = ogaVar.a();
            }
            w41Var.k();
            w41Var.m(str);
            w41Var.l(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        if (((qcd) this.d) == b) {
            return this;
        }
        if (k40VarArr != null && (k40Var = k40VarArr[b.ordinal()]) != null) {
            return k40Var;
        }
        return new k40(w41Var, g26Var, b, k40VarArr);
    }

    public final sc3 b() {
        boolean z;
        Context context;
        Context context2 = (Context) this.b;
        boolean z2 = true;
        p5f.p(!this.a);
        this.a = true;
        if (((j37) this.d) == null) {
            this.d = new j37(new x30[0]);
        }
        u50 u50Var = (u50) this.f;
        oc3 oc3Var = (oc3) this.g;
        if (u50Var == null) {
            if (oc3Var == null) {
                this.g = new oc3(context2);
            }
            if (((um7) this.e) == null) {
                this.e = um7.b;
            }
            ?? obj = new Object();
            b10 b10Var = null;
            if (context2 != null) {
                context = context2.getApplicationContext();
            } else {
                context = null;
            }
            obj.a = context;
            obj.c = um7.b;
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
            oc3 oc3Var2 = (oc3) this.g;
            obj.b = oc3Var2;
            obj.c = (um7) this.e;
            if (oc3Var2 == null) {
                obj.b = new oc3(context3);
            }
            this.f = new u50(obj);
        } else {
            if (oc3Var == null) {
                z = true;
            } else {
                z = false;
            }
            p5f.p(z);
            if (((um7) this.e) != null) {
                z2 = false;
            }
            p5f.p(z2);
        }
        return new sc3(this);
    }

    public final void c(oga ogaVar, int i) {
        w41 w41Var = (w41) this.b;
        ogaVar.getClass();
        int ordinal = ((qcd) this.d).ordinal();
        boolean z = true;
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (!w41Var.b) {
                        w41Var.l(',');
                    }
                    w41Var.k();
                    kod.a((g26) this.c, ogaVar);
                    k(ogaVar.g(i));
                    w41Var.l(':');
                    w41Var.n();
                    return;
                }
                if (i == 0) {
                    this.a = true;
                }
                if (i == 1) {
                    w41Var.l(',');
                    w41Var.n();
                    this.a = false;
                    return;
                }
                return;
            } else if (!w41Var.b) {
                if (i % 2 == 0) {
                    w41Var.l(',');
                    w41Var.k();
                } else {
                    w41Var.l(':');
                    w41Var.n();
                    z = false;
                }
                this.a = z;
                return;
            } else {
                this.a = true;
                w41Var.k();
                return;
            }
        }
        if (!w41Var.b) {
            w41Var.l(',');
        }
        w41Var.k();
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

    public final void f(oga ogaVar, int i, long j) {
        ogaVar.getClass();
        c(ogaVar, i);
        e(j);
    }

    public final void g() {
        ((il1) ((w41) this.b).c).c("null");
    }

    public final void h(oga ogaVar, int i, x26 x26Var, Object obj) {
        ogaVar.getClass();
        x26Var.getClass();
        ogaVar.getClass();
        x26Var.getClass();
        c(ogaVar, i);
        if (x26Var.d().c()) {
            j(x26Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(x26Var, obj);
        }
    }

    public final void i(oga ogaVar, int i, x26 x26Var, Object obj) {
        ogaVar.getClass();
        x26Var.getClass();
        c(ogaVar, i);
        j(x26Var, obj);
    }

    public final void j(defpackage.x26 r5, java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k40.j(x26, java.lang.Object):void");
    }

    public final void k(String str) {
        str.getClass();
        ((w41) this.b).m(str);
    }

    public final void l(oga ogaVar) {
        ogaVar.getClass();
        w41 w41Var = (w41) this.b;
        w41Var.b = false;
        w41Var.l(((qcd) this.d).b);
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.g;
        for (int i = 0; i < arrayList.size(); i++) {
            ((View) arrayList.get(i)).invalidate();
        }
    }

    public final boolean o(boolean z) {
        if (!this.a) {
            if (((sx2) this.f).h || z) {
                dv7 dv7Var = (dv7) this.e;
                if (dv7Var != null) {
                    dv7Var.n((ux2) this.b, dv7.N);
                }
                Handler handler = (Handler) this.c;
                if (handler != null) {
                    handler.removeCallbacks((ab2) this.g);
                }
                this.a = true;
                g64 g64Var = (g64) this.d;
                Intent intent = (Intent) g64Var.c;
                String str = LaunchActivity.C1;
                ((LaunchActivity) g64Var.b).V(intent, true, false, false, null, true, false);
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean p(oga ogaVar) {
        return false;
    }

    public k40(w41 w41Var, g26 g26Var, qcd qcdVar, k40[] k40VarArr) {
        this.b = w41Var;
        this.c = g26Var;
        this.d = qcdVar;
        this.e = k40VarArr;
        int ordinal = qcdVar.ordinal();
        if (k40VarArr != null) {
            k40 k40Var = k40VarArr[ordinal];
            if (k40Var == null && k40Var == this) {
                return;
            }
            k40VarArr[ordinal] = this;
        }
    }
}
