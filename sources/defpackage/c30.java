package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class c30 {
    public boolean a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public c30(Context context, byte b) {
        switch (b) {
            case 2:
                this.b = context;
                this.c = rz.f;
                return;
            default:
                this.d = e30.a;
                this.a = true;
                this.g = h30.H;
                this.b = context;
                return;
        }
    }

    public static void n(g44 g44Var) {
        ?? obj = new Object();
        obj.b = new yv2(obj, (byte) 0);
        obj.d = g44Var;
        int i = wec.t0;
        obj.g = new fe2(obj, (byte) 15);
        obj.f = wv2.r(i);
        obj.e = lq7.f(i);
        obj.c = new Handler(Looper.myLooper());
        if (!obj.o(false)) {
            ((lq7) obj.e).a((yv2) obj.b, lq7.N);
            ((Handler) obj.c).postDelayed((fe2) obj.g, 1000L);
        }
    }

    public final c30 a(hca hcaVar) {
        c30 c30Var;
        c30[] c30VarArr = (c30[]) this.e;
        hcaVar.getClass();
        uy5 uy5Var = (uy5) this.c;
        a8d b = w7f.b(uy5Var, hcaVar);
        char c = b.a;
        o31 o31Var = (o31) this.b;
        o31Var.l(c);
        o31Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = hcaVar.a();
            }
            o31Var.k();
            o31Var.m(str);
            o31Var.l(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        if (((a8d) this.d) == b) {
            return this;
        }
        if (c30VarArr != null && (c30Var = c30VarArr[b.ordinal()]) != null) {
            return c30Var;
        }
        return new c30(o31Var, uy5Var, b, c30VarArr);
    }

    public final va3 b() {
        boolean z;
        rz rzVar;
        Context context = (Context) this.b;
        boolean z2 = true;
        u0f.p(!this.a);
        this.a = true;
        if (((wz6) this.d) == null) {
            this.d = new wz6(new p20[0]);
        }
        m40 m40Var = (m40) this.f;
        ra3 ra3Var = (ra3) this.g;
        if (m40Var == null) {
            if (ra3Var == null) {
                this.g = new ra3(context);
            }
            if (((cj7) this.e) == null) {
                this.e = cj7.b;
            }
            a3d a3dVar = new a3d(context);
            if (context != null) {
                rzVar = null;
            } else {
                rzVar = (rz) this.c;
            }
            Context context2 = (Context) a3dVar.b;
            if (context2 == null) {
                a3dVar.e = rzVar;
            }
            ra3 ra3Var2 = (ra3) this.g;
            a3dVar.c = ra3Var2;
            a3dVar.d = (cj7) this.e;
            if (ra3Var2 == null) {
                a3dVar.c = new ra3(context2);
            }
            this.f = new m40(a3dVar);
        } else {
            if (ra3Var == null) {
                z = true;
            } else {
                z = false;
            }
            u0f.p(z);
            if (((cj7) this.e) != null) {
                z2 = false;
            }
            u0f.p(z2);
        }
        return new va3(this);
    }

    public final void c(hca hcaVar, int i) {
        o31 o31Var = (o31) this.b;
        hcaVar.getClass();
        int ordinal = ((a8d) this.d).ordinal();
        boolean z = true;
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (!o31Var.b) {
                        o31Var.l(',');
                    }
                    o31Var.k();
                    tjd.a((uy5) this.c, hcaVar);
                    k(hcaVar.g(i));
                    o31Var.l(':');
                    o31Var.n();
                    return;
                }
                if (i == 0) {
                    this.a = true;
                }
                if (i == 1) {
                    o31Var.l(',');
                    o31Var.n();
                    this.a = false;
                    return;
                }
                return;
            } else if (!o31Var.b) {
                if (i % 2 == 0) {
                    o31Var.l(',');
                    o31Var.k();
                } else {
                    o31Var.l(':');
                    o31Var.n();
                    z = false;
                }
                this.a = z;
                return;
            } else {
                this.a = true;
                o31Var.k();
                return;
            }
        }
        if (!o31Var.b) {
            o31Var.l(',');
        }
        o31Var.k();
    }

    public final void d(int i) {
        if (this.a) {
            k(String.valueOf(i));
        } else {
            ((yj1) ((o31) this.b).c).c(String.valueOf(i));
        }
    }

    public final void e(long j) {
        if (this.a) {
            k(String.valueOf(j));
        } else {
            ((yj1) ((o31) this.b).c).c(String.valueOf(j));
        }
    }

    public final void f(hca hcaVar, int i, long j) {
        hcaVar.getClass();
        c(hcaVar, i);
        e(j);
    }

    public final void g() {
        ((yj1) ((o31) this.b).c).c("null");
    }

    public final void h(hca hcaVar, int i, lz5 lz5Var, Object obj) {
        hcaVar.getClass();
        lz5Var.getClass();
        hcaVar.getClass();
        lz5Var.getClass();
        c(hcaVar, i);
        if (lz5Var.d().c()) {
            j(lz5Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(lz5Var, obj);
        }
    }

    public final void i(hca hcaVar, int i, lz5 lz5Var, Object obj) {
        hcaVar.getClass();
        lz5Var.getClass();
        c(hcaVar, i);
        j(lz5Var, obj);
    }

    public final void j(defpackage.lz5 r5, java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c30.j(lz5, java.lang.Object):void");
    }

    public final void k(String str) {
        str.getClass();
        ((o31) this.b).m(str);
    }

    public final void l(hca hcaVar) {
        hcaVar.getClass();
        o31 o31Var = (o31) this.b;
        o31Var.b = false;
        o31Var.l(((a8d) this.d).b);
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.g;
        for (int i = 0; i < arrayList.size(); i++) {
            ((View) arrayList.get(i)).invalidate();
        }
    }

    public final boolean o(boolean z) {
        if (!this.a) {
            if (((wv2) this.f).h || z) {
                lq7 lq7Var = (lq7) this.e;
                if (lq7Var != null) {
                    lq7Var.n((yv2) this.b, lq7.N);
                }
                Handler handler = (Handler) this.c;
                if (handler != null) {
                    handler.removeCallbacks((fe2) this.g);
                }
                this.a = true;
                g44 g44Var = (g44) this.d;
                Intent intent = (Intent) g44Var.c;
                String str = LaunchActivity.C1;
                ((LaunchActivity) g44Var.b).V(intent, true, false, false, null, true, false);
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean p(hca hcaVar) {
        return false;
    }

    public c30(o31 o31Var, uy5 uy5Var, a8d a8dVar, c30[] c30VarArr) {
        this.b = o31Var;
        this.c = uy5Var;
        this.d = a8dVar;
        this.e = c30VarArr;
        int ordinal = a8dVar.ordinal();
        if (c30VarArr != null) {
            c30 c30Var = c30VarArr[ordinal];
            if (c30Var == null && c30Var == this) {
                return;
            }
            c30VarArr[ordinal] = this;
        }
    }
}
