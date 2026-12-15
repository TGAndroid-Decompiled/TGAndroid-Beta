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

    public static void n(v64 v64Var) {
        ?? obj = new Object();
        obj.b = new dy2(obj, (byte) 0);
        obj.d = v64Var;
        int i = glc.t0;
        obj.g = new pe2(obj, (byte) 17);
        obj.f = by2.r(i);
        obj.e = sv7.f(i);
        obj.c = new Handler(Looper.myLooper());
        if (!obj.o(false)) {
            ((sv7) obj.e).a((dy2) obj.b, sv7.N);
            ((Handler) obj.c).postDelayed((pe2) obj.g, 1000L);
        }
    }

    public final k40 a(pha phaVar) {
        k40 k40Var;
        k40[] k40VarArr = (k40[]) this.e;
        phaVar.getClass();
        d36 d36Var = (d36) this.c;
        med b = ref.b(d36Var, phaVar);
        char c = b.a;
        w41 w41Var = (w41) this.b;
        w41Var.n(c);
        w41Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = phaVar.a();
            }
            w41Var.m();
            w41Var.o(str);
            w41Var.n(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        if (((med) this.d) == b) {
            return this;
        }
        if (k40VarArr != null && (k40Var = k40VarArr[b.ordinal()]) != null) {
            return k40Var;
        }
        return new k40(w41Var, d36Var, b, k40VarArr);
    }

    public final ed3 b() {
        boolean z;
        Context context;
        Context context2 = (Context) this.b;
        boolean z2 = true;
        m7f.p(!this.a);
        this.a = true;
        if (((w37) this.d) == null) {
            this.d = new w37(new w30[0]);
        }
        v50 v50Var = (v50) this.f;
        ad3 ad3Var = (ad3) this.g;
        if (v50Var == null) {
            if (ad3Var == null) {
                this.g = new ad3(context2);
            }
            if (((in7) this.e) == null) {
                this.e = in7.b;
            }
            ?? obj = new Object();
            b10 b10Var = null;
            if (context2 != null) {
                context = context2.getApplicationContext();
            } else {
                context = null;
            }
            obj.a = context;
            obj.c = in7.b;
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
            obj.c = (in7) this.e;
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
            m7f.p(z);
            if (((in7) this.e) != null) {
                z2 = false;
            }
            m7f.p(z2);
        }
        return new ed3(this);
    }

    public final void c(pha phaVar, int i) {
        w41 w41Var = (w41) this.b;
        phaVar.getClass();
        int ordinal = ((med) this.d).ordinal();
        boolean z = true;
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (!w41Var.b) {
                        w41Var.n(',');
                    }
                    w41Var.m();
                    hqd.a((d36) this.c, phaVar);
                    k(phaVar.g(i));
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

    public final void f(pha phaVar, int i, long j) {
        phaVar.getClass();
        c(phaVar, i);
        e(j);
    }

    public final void g() {
        ((il1) ((w41) this.b).c).c("null");
    }

    public final void h(pha phaVar, int i, u36 u36Var, Object obj) {
        phaVar.getClass();
        u36Var.getClass();
        phaVar.getClass();
        u36Var.getClass();
        c(phaVar, i);
        if (u36Var.d().c()) {
            j(u36Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(u36Var, obj);
        }
    }

    public final void i(pha phaVar, int i, u36 u36Var, Object obj) {
        phaVar.getClass();
        u36Var.getClass();
        c(phaVar, i);
        j(u36Var, obj);
    }

    public final void j(defpackage.u36 r5, java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k40.j(u36, java.lang.Object):void");
    }

    public final void k(String str) {
        str.getClass();
        ((w41) this.b).o(str);
    }

    public final void l(pha phaVar) {
        phaVar.getClass();
        w41 w41Var = (w41) this.b;
        w41Var.b = false;
        w41Var.n(((med) this.d).b);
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
                sv7 sv7Var = (sv7) this.e;
                if (sv7Var != null) {
                    sv7Var.n((dy2) this.b, sv7.N);
                }
                Handler handler = (Handler) this.c;
                if (handler != null) {
                    handler.removeCallbacks((pe2) this.g);
                }
                this.a = true;
                v64 v64Var = (v64) this.d;
                Intent intent = (Intent) v64Var.c;
                String str = LaunchActivity.D1;
                ((LaunchActivity) v64Var.b).V(intent, true, false, false, null, true, false);
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean p(pha phaVar) {
        return false;
    }

    public k40(w41 w41Var, d36 d36Var, med medVar, k40[] k40VarArr) {
        this.b = w41Var;
        this.c = d36Var;
        this.d = medVar;
        this.e = k40VarArr;
        int ordinal = medVar.ordinal();
        if (k40VarArr != null) {
            k40 k40Var = k40VarArr[ordinal];
            if (k40Var == null && k40Var == this) {
                return;
            }
            k40VarArr[ordinal] = this;
        }
    }
}
