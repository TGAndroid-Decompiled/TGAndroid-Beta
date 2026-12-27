package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class s50 {
    public boolean a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public s50(Context context, byte b) {
        switch (b) {
            case 2:
                this.b = context;
                this.c = f20.f;
                return;
            default:
                this.d = u50.a;
                this.a = true;
                this.g = y50.H;
                this.b = context;
                return;
        }
    }

    public static void n(j04 j04Var) {
        ?? obj = new Object();
        obj.b = new d03(obj, (byte) 0);
        obj.d = j04Var;
        int i = mfe.w0;
        obj.g = new xc2(obj, (byte) 19);
        obj.f = b03.r(i);
        obj.e = e38.f(i);
        obj.c = new Handler(Looper.myLooper());
        if (!obj.o(false)) {
            ((e38) obj.e).a((d03) obj.b, e38.N);
            ((Handler) obj.c).postDelayed((xc2) obj.g, 1000L);
        }
    }

    public final s50 a(xqa xqaVar) {
        s50 s50Var;
        s50[] s50VarArr = (s50[]) this.e;
        xqaVar.getClass();
        j96 j96Var = (j96) this.c;
        taf b = obh.b(j96Var, xqaVar);
        char c = b.a;
        h61 h61Var = (h61) this.b;
        h61Var.l(c);
        h61Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = xqaVar.a();
            }
            h61Var.k();
            h61Var.m(str);
            h61Var.l(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        if (((taf) this.d) == b) {
            return this;
        }
        if (s50VarArr != null && (s50Var = s50VarArr[b.ordinal()]) != null) {
            return s50Var;
        }
        return new s50(h61Var, j96Var, b, s50VarArr);
    }

    public final of3 b() {
        boolean z;
        f20 f20Var;
        Context context = (Context) this.b;
        boolean z2 = true;
        i4h.q(!this.a);
        this.a = true;
        if (((t63) this.d) == null) {
            this.d = new t63(new f50[0]);
        }
        e70 e70Var = (e70) this.f;
        kf3 kf3Var = (kf3) this.g;
        if (e70Var == null) {
            if (kf3Var == null) {
                this.g = new kf3(context);
            }
            if (((yhg) this.e) == null) {
                this.e = yhg.a;
            }
            t5f t5fVar = new t5f(context);
            if (context != null) {
                f20Var = null;
            } else {
                f20Var = (f20) this.c;
            }
            Context context2 = (Context) t5fVar.b;
            if (context2 == null) {
                t5fVar.e = f20Var;
            }
            kf3 kf3Var2 = (kf3) this.g;
            t5fVar.c = kf3Var2;
            t5fVar.d = (yhg) this.e;
            if (kf3Var2 == null) {
                t5fVar.c = new kf3(context2);
            }
            this.f = new e70(t5fVar);
        } else {
            if (kf3Var == null) {
                z = true;
            } else {
                z = false;
            }
            i4h.q(z);
            if (((yhg) this.e) != null) {
                z2 = false;
            }
            i4h.q(z2);
        }
        return new of3(this);
    }

    public final void c(xqa xqaVar, int i) {
        h61 h61Var = (h61) this.b;
        xqaVar.getClass();
        int ordinal = ((taf) this.d).ordinal();
        boolean z = true;
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (!h61Var.b) {
                        h61Var.l(',');
                    }
                    h61Var.k();
                    qmf.a((j96) this.c, xqaVar);
                    k(xqaVar.g(i));
                    h61Var.l(':');
                    h61Var.n();
                    return;
                }
                if (i == 0) {
                    this.a = true;
                }
                if (i == 1) {
                    h61Var.l(',');
                    h61Var.n();
                    this.a = false;
                    return;
                }
                return;
            } else if (!h61Var.b) {
                if (i % 2 == 0) {
                    h61Var.l(',');
                    h61Var.k();
                } else {
                    h61Var.l(':');
                    h61Var.n();
                    z = false;
                }
                this.a = z;
                return;
            } else {
                this.a = true;
                h61Var.k();
                return;
            }
        }
        if (!h61Var.b) {
            h61Var.l(',');
        }
        h61Var.k();
    }

    public final void d(int i) {
        if (this.a) {
            k(String.valueOf(i));
        } else {
            ((wm1) ((h61) this.b).c).c(String.valueOf(i));
        }
    }

    public final void e(long j) {
        if (this.a) {
            k(String.valueOf(j));
        } else {
            ((wm1) ((h61) this.b).c).c(String.valueOf(j));
        }
    }

    public final void f(xqa xqaVar, int i, long j) {
        xqaVar.getClass();
        c(xqaVar, i);
        e(j);
    }

    public final void g() {
        ((wm1) ((h61) this.b).c).c("null");
    }

    public final void h(xqa xqaVar, int i, aa6 aa6Var, Object obj) {
        xqaVar.getClass();
        aa6Var.getClass();
        xqaVar.getClass();
        aa6Var.getClass();
        c(xqaVar, i);
        if (aa6Var.d().c()) {
            j(aa6Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(aa6Var, obj);
        }
    }

    public final void i(xqa xqaVar, int i, aa6 aa6Var, Object obj) {
        xqaVar.getClass();
        aa6Var.getClass();
        c(xqaVar, i);
        j(aa6Var, obj);
    }

    public final void j(defpackage.aa6 r5, java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s50.j(aa6, java.lang.Object):void");
    }

    public final void k(String str) {
        str.getClass();
        ((h61) this.b).m(str);
    }

    public final void l(xqa xqaVar) {
        xqaVar.getClass();
        h61 h61Var = (h61) this.b;
        h61Var.b = false;
        h61Var.l(((taf) this.d).b);
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.g;
        for (int i = 0; i < arrayList.size(); i++) {
            ((View) arrayList.get(i)).invalidate();
        }
    }

    public final boolean o(boolean z) {
        if (!this.a) {
            if (((b03) this.f).h || z) {
                e38 e38Var = (e38) this.e;
                if (e38Var != null) {
                    e38Var.n((d03) this.b, e38.N);
                }
                Handler handler = (Handler) this.c;
                if (handler != null) {
                    handler.removeCallbacks((xc2) this.g);
                }
                this.a = true;
                j04 j04Var = (j04) this.d;
                Intent intent = (Intent) j04Var.c;
                String str = LaunchActivity.I1;
                ((LaunchActivity) j04Var.b).W(intent, true, false, false, null, true, false);
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean p(xqa xqaVar) {
        return false;
    }

    public s50(h61 h61Var, j96 j96Var, taf tafVar, s50[] s50VarArr) {
        this.b = h61Var;
        this.c = j96Var;
        this.d = tafVar;
        this.e = s50VarArr;
        int ordinal = tafVar.ordinal();
        if (s50VarArr != null) {
            s50 s50Var = s50VarArr[ordinal];
            if (s50Var == null && s50Var == this) {
                return;
            }
            s50VarArr[ordinal] = this;
        }
    }
}
