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

    public static void n(d44 d44Var) {
        ?? obj = new Object();
        obj.b = new wv2(obj, (byte) 0);
        obj.d = d44Var;
        int i = pdc.t0;
        obj.g = new ee2(obj, (byte) 15);
        obj.f = uv2.r(i);
        obj.e = ep7.f(i);
        obj.c = new Handler(Looper.myLooper());
        if (!obj.o(false)) {
            ((ep7) obj.e).a((wv2) obj.b, ep7.N);
            ((Handler) obj.c).postDelayed((ee2) obj.g, 1000L);
        }
    }

    public final c30 a(bba bbaVar) {
        c30 c30Var;
        c30[] c30VarArr = (c30[]) this.e;
        bbaVar.getClass();
        rx5 rx5Var = (rx5) this.c;
        h6d b = c6f.b(rx5Var, bbaVar);
        char c = b.a;
        o31 o31Var = (o31) this.b;
        o31Var.k(c);
        o31Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = bbaVar.a();
            }
            o31Var.j();
            o31Var.l(str);
            o31Var.k(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        if (((h6d) this.d) == b) {
            return this;
        }
        if (c30VarArr != null && (c30Var = c30VarArr[b.ordinal()]) != null) {
            return c30Var;
        }
        return new c30(o31Var, rx5Var, b, c30VarArr);
    }

    public final sa3 b() {
        boolean z;
        rz rzVar;
        Context context = (Context) this.b;
        boolean z2 = true;
        yye.p(!this.a);
        this.a = true;
        if (((vy6) this.d) == null) {
            this.d = new vy6(new p20[0]);
        }
        m40 m40Var = (m40) this.f;
        oa3 oa3Var = (oa3) this.g;
        if (m40Var == null) {
            if (oa3Var == null) {
                this.g = new oa3(context);
            }
            if (((zh7) this.e) == null) {
                this.e = zh7.b;
            }
            i1d i1dVar = new i1d(context);
            if (context != null) {
                rzVar = null;
            } else {
                rzVar = (rz) this.c;
            }
            Context context2 = (Context) i1dVar.b;
            if (context2 == null) {
                i1dVar.e = rzVar;
            }
            oa3 oa3Var2 = (oa3) this.g;
            i1dVar.c = oa3Var2;
            i1dVar.d = (zh7) this.e;
            if (oa3Var2 == null) {
                i1dVar.c = new oa3(context2);
            }
            this.f = new m40(i1dVar);
        } else {
            if (oa3Var == null) {
                z = true;
            } else {
                z = false;
            }
            yye.p(z);
            if (((zh7) this.e) != null) {
                z2 = false;
            }
            yye.p(z2);
        }
        return new sa3(this);
    }

    public final void c(bba bbaVar, int i) {
        o31 o31Var = (o31) this.b;
        bbaVar.getClass();
        int ordinal = ((h6d) this.d).ordinal();
        boolean z = true;
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (!o31Var.b) {
                        o31Var.k(',');
                    }
                    o31Var.j();
                    aid.a((rx5) this.c, bbaVar);
                    k(bbaVar.g(i));
                    o31Var.k(':');
                    o31Var.m();
                    return;
                }
                if (i == 0) {
                    this.a = true;
                }
                if (i == 1) {
                    o31Var.k(',');
                    o31Var.m();
                    this.a = false;
                    return;
                }
                return;
            } else if (!o31Var.b) {
                if (i % 2 == 0) {
                    o31Var.k(',');
                    o31Var.j();
                } else {
                    o31Var.k(':');
                    o31Var.m();
                    z = false;
                }
                this.a = z;
                return;
            } else {
                this.a = true;
                o31Var.j();
                return;
            }
        }
        if (!o31Var.b) {
            o31Var.k(',');
        }
        o31Var.j();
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

    public final void f(bba bbaVar, int i, long j) {
        bbaVar.getClass();
        c(bbaVar, i);
        e(j);
    }

    public final void g() {
        ((yj1) ((o31) this.b).c).c("null");
    }

    public final void h(bba bbaVar, int i, iy5 iy5Var, Object obj) {
        bbaVar.getClass();
        iy5Var.getClass();
        bbaVar.getClass();
        iy5Var.getClass();
        c(bbaVar, i);
        if (iy5Var.d().c()) {
            j(iy5Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(iy5Var, obj);
        }
    }

    public final void i(bba bbaVar, int i, iy5 iy5Var, Object obj) {
        bbaVar.getClass();
        iy5Var.getClass();
        c(bbaVar, i);
        j(iy5Var, obj);
    }

    public final void j(defpackage.iy5 r5, java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c30.j(iy5, java.lang.Object):void");
    }

    public final void k(String str) {
        str.getClass();
        ((o31) this.b).l(str);
    }

    public final void l(bba bbaVar) {
        bbaVar.getClass();
        o31 o31Var = (o31) this.b;
        o31Var.b = false;
        o31Var.k(((h6d) this.d).b);
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.g;
        for (int i = 0; i < arrayList.size(); i++) {
            ((View) arrayList.get(i)).invalidate();
        }
    }

    public final boolean o(boolean z) {
        if (!this.a) {
            if (((uv2) this.f).h || z) {
                ep7 ep7Var = (ep7) this.e;
                if (ep7Var != null) {
                    ep7Var.n((wv2) this.b, ep7.N);
                }
                Handler handler = (Handler) this.c;
                if (handler != null) {
                    handler.removeCallbacks((ee2) this.g);
                }
                this.a = true;
                d44 d44Var = (d44) this.d;
                Intent intent = (Intent) d44Var.c;
                String str = LaunchActivity.C1;
                ((LaunchActivity) d44Var.b).V(intent, true, false, false, null, true, false);
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean p(bba bbaVar) {
        return false;
    }

    public c30(o31 o31Var, rx5 rx5Var, h6d h6dVar, c30[] c30VarArr) {
        this.b = o31Var;
        this.c = rx5Var;
        this.d = h6dVar;
        this.e = c30VarArr;
        int ordinal = h6dVar.ordinal();
        if (c30VarArr != null) {
            c30 c30Var = c30VarArr[ordinal];
            if (c30Var == null && c30Var == this) {
                return;
            }
            c30VarArr[ordinal] = this;
        }
    }
}
