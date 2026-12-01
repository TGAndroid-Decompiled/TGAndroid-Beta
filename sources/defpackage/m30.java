package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;
public final class m30 {
    public boolean a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;

    public m30(Context context, byte b) {
        switch (b) {
            case 2:
                this.b = context;
                this.c = d00.f;
                return;
            default:
                this.d = o30.a;
                this.a = true;
                this.g = r30.H;
                this.b = context;
                return;
        }
    }

    public static void n(d54 d54Var) {
        ?? obj = new Object();
        obj.b = new rw2(obj, (byte) 0);
        obj.d = d54Var;
        int i = bgc.t0;
        obj.g = new od2(obj, (byte) 17);
        obj.f = pw2.r(i);
        obj.e = nr7.f(i);
        obj.c = new Handler(Looper.myLooper());
        if (!obj.o(false)) {
            ((nr7) obj.e).a((rw2) obj.b, nr7.N);
            ((Handler) obj.c).postDelayed((od2) obj.g, 1000L);
        }
    }

    public final m30 a(lda ldaVar) {
        m30 m30Var;
        m30[] m30VarArr = (m30[]) this.e;
        ldaVar.getClass();
        sz5 sz5Var = (sz5) this.c;
        d9d b = z8f.b(sz5Var, ldaVar);
        char c = b.a;
        z31 z31Var = (z31) this.b;
        z31Var.k(c);
        z31Var.b = true;
        String str = (String) this.f;
        if (str != null) {
            String str2 = (String) this.g;
            if (str2 == null) {
                str2 = ldaVar.a();
            }
            z31Var.j();
            z31Var.l(str);
            z31Var.k(':');
            k(str2);
            this.f = null;
            this.g = null;
        }
        if (((d9d) this.d) == b) {
            return this;
        }
        if (m30VarArr != null && (m30Var = m30VarArr[b.ordinal()]) != null) {
            return m30Var;
        }
        return new m30(z31Var, sz5Var, b, m30VarArr);
    }

    public final pb3 b() {
        boolean z;
        d00 d00Var;
        Context context = (Context) this.b;
        boolean z2 = true;
        x1f.p(!this.a);
        this.a = true;
        if (((v07) this.d) == null) {
            this.d = new v07(new z20[0]);
        }
        w40 w40Var = (w40) this.f;
        lb3 lb3Var = (lb3) this.g;
        if (w40Var == null) {
            if (lb3Var == null) {
                this.g = new lb3(context);
            }
            if (((dk7) this.e) == null) {
                this.e = dk7.b;
            }
            d4d d4dVar = new d4d(context);
            if (context != null) {
                d00Var = null;
            } else {
                d00Var = (d00) this.c;
            }
            Context context2 = (Context) d4dVar.b;
            if (context2 == null) {
                d4dVar.e = d00Var;
            }
            lb3 lb3Var2 = (lb3) this.g;
            d4dVar.c = lb3Var2;
            d4dVar.d = (dk7) this.e;
            if (lb3Var2 == null) {
                d4dVar.c = new lb3(context2);
            }
            this.f = new w40(d4dVar);
        } else {
            if (lb3Var == null) {
                z = true;
            } else {
                z = false;
            }
            x1f.p(z);
            if (((dk7) this.e) != null) {
                z2 = false;
            }
            x1f.p(z2);
        }
        return new pb3(this);
    }

    public final void c(lda ldaVar, int i) {
        z31 z31Var = (z31) this.b;
        ldaVar.getClass();
        int ordinal = ((d9d) this.d).ordinal();
        boolean z = true;
        if (ordinal != 1) {
            if (ordinal != 2) {
                if (ordinal != 3) {
                    if (!z31Var.b) {
                        z31Var.k(',');
                    }
                    z31Var.j();
                    wkd.a((sz5) this.c, ldaVar);
                    k(ldaVar.g(i));
                    z31Var.k(':');
                    z31Var.m();
                    return;
                }
                if (i == 0) {
                    this.a = true;
                }
                if (i == 1) {
                    z31Var.k(',');
                    z31Var.m();
                    this.a = false;
                    return;
                }
                return;
            } else if (!z31Var.b) {
                if (i % 2 == 0) {
                    z31Var.k(',');
                    z31Var.j();
                } else {
                    z31Var.k(':');
                    z31Var.m();
                    z = false;
                }
                this.a = z;
                return;
            } else {
                this.a = true;
                z31Var.j();
                return;
            }
        }
        if (!z31Var.b) {
            z31Var.k(',');
        }
        z31Var.j();
    }

    public final void d(int i) {
        if (this.a) {
            k(String.valueOf(i));
        } else {
            ((kk1) ((z31) this.b).c).c(String.valueOf(i));
        }
    }

    public final void e(long j) {
        if (this.a) {
            k(String.valueOf(j));
        } else {
            ((kk1) ((z31) this.b).c).c(String.valueOf(j));
        }
    }

    public final void f(lda ldaVar, int i, long j) {
        ldaVar.getClass();
        c(ldaVar, i);
        e(j);
    }

    public final void g() {
        ((kk1) ((z31) this.b).c).c("null");
    }

    public final void h(lda ldaVar, int i, j06 j06Var, Object obj) {
        ldaVar.getClass();
        j06Var.getClass();
        ldaVar.getClass();
        j06Var.getClass();
        c(ldaVar, i);
        if (j06Var.d().c()) {
            j(j06Var, obj);
        } else if (obj == null) {
            g();
        } else {
            j(j06Var, obj);
        }
    }

    public final void i(lda ldaVar, int i, j06 j06Var, Object obj) {
        ldaVar.getClass();
        j06Var.getClass();
        c(ldaVar, i);
        j(j06Var, obj);
    }

    public final void j(defpackage.j06 r5, java.lang.Object r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m30.j(j06, java.lang.Object):void");
    }

    public final void k(String str) {
        str.getClass();
        ((z31) this.b).l(str);
    }

    public final void l(lda ldaVar) {
        ldaVar.getClass();
        z31 z31Var = (z31) this.b;
        z31Var.b = false;
        z31Var.k(((d9d) this.d).b);
    }

    public final void m() {
        ArrayList arrayList = (ArrayList) this.g;
        for (int i = 0; i < arrayList.size(); i++) {
            ((View) arrayList.get(i)).invalidate();
        }
    }

    public final boolean o(boolean z) {
        if (!this.a) {
            if (((pw2) this.f).h || z) {
                nr7 nr7Var = (nr7) this.e;
                if (nr7Var != null) {
                    nr7Var.n((rw2) this.b, nr7.N);
                }
                Handler handler = (Handler) this.c;
                if (handler != null) {
                    handler.removeCallbacks((od2) this.g);
                }
                this.a = true;
                d54 d54Var = (d54) this.d;
                Intent intent = (Intent) d54Var.c;
                String str = LaunchActivity.C1;
                ((LaunchActivity) d54Var.b).V(intent, true, false, false, null, true, false);
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean p(lda ldaVar) {
        return false;
    }

    public m30(z31 z31Var, sz5 sz5Var, d9d d9dVar, m30[] m30VarArr) {
        this.b = z31Var;
        this.c = sz5Var;
        this.d = d9dVar;
        this.e = m30VarArr;
        int ordinal = d9dVar.ordinal();
        if (m30VarArr != null) {
            m30 m30Var = m30VarArr[ordinal];
            if (m30Var == null && m30Var == this) {
                return;
            }
            m30VarArr[ordinal] = this;
        }
    }
}
