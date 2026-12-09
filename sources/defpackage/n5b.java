package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class n5b {
    public final e a;
    public final long b;
    public final e41 c;
    public final y31 d;
    public final c41 e;
    public final r5b f;
    public int g;
    public long h;
    public va i;
    public final ArrayList j = new ArrayList();
    public final HashSet k = new HashSet();
    public final long l = System.currentTimeMillis();
    public boolean m = true;
    public boolean n;
    public boolean o;
    public final m5b p;

    public n5b(e eVar, long j) {
        ?? r2 = new Runnable(this) {
            public final n5b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                n5b n5bVar = this.b;
                switch (b) {
                    case 0:
                        n5bVar.a();
                        return;
                    default:
                        if (!n5bVar.n && !n5bVar.o && n5bVar.m) {
                            n5bVar.n = true;
                            va vaVar = n5bVar.i;
                            if (vaVar != null) {
                                vaVar.a(n5bVar.k);
                            }
                            if (n5bVar.e != null) {
                                n5bVar.c.b();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        this.p = r2;
        this.a = eVar;
        this.b = j;
        Context q = s5b.q(eVar);
        y31 y31Var = new y31(q, eVar.getResourceProvider());
        this.d = y31Var;
        y31Var.a.f(2131624224, 32, 32, null);
        ?? x31Var = new x31(q, eVar.getResourceProvider());
        this.f = x31Var;
        x31Var.b = 3000L;
        int i = nwb.vj;
        iwb resourceProvider = eVar.getResourceProvider();
        zma zmaVar = new zma((byte) 12);
        zma zmaVar2 = new zma((byte) 13);
        int P = lxb.P(i, -1, 0, 0.0f, resourceProvider);
        zmaVar2.c(P, x31Var);
        fxb w = lxb.w(101, x31Var);
        w.c(i, -1, 0, 0.0f, resourceProvider);
        w.n = zmaVar;
        w.o = zmaVar2;
        w.m = false;
        w.g = P;
        c41 c41Var = new c41(eVar.getResourceProvider(), q, true, false);
        this.e = c41Var;
        c41Var.e(kh6.M0(2131744613, null));
        c41Var.b = new Runnable(this) {
            public final n5b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                n5b n5bVar = this.b;
                switch (b) {
                    case 0:
                        n5bVar.a();
                        return;
                    default:
                        if (!n5bVar.n && !n5bVar.o && n5bVar.m) {
                            n5bVar.n = true;
                            va vaVar = n5bVar.i;
                            if (vaVar != null) {
                                vaVar.a(n5bVar.k);
                            }
                            if (n5bVar.e != null) {
                                n5bVar.c.b();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        c41Var.addView((View) x31Var, k1f.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        c41Var.e.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(30.0f), bm.M(8.0f));
        y31Var.setButton(c41Var);
        e41 b = m41.b0(eVar).b(y31Var, -1);
        this.c = b;
        b.s = false;
        b.k(true);
        b.w = new Runnable(this) {
            public final n5b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r2;
                n5b n5bVar = this.b;
                switch (b2) {
                    case 0:
                        n5bVar.a();
                        return;
                    default:
                        if (!n5bVar.n && !n5bVar.o && n5bVar.m) {
                            n5bVar.n = true;
                            va vaVar = n5bVar.i;
                            if (vaVar != null) {
                                vaVar.a(n5bVar.k);
                            }
                            if (n5bVar.e != null) {
                                n5bVar.c.b();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        bm.r(r2);
        bm.g3(r2, 3000L);
    }

    public final void a() {
        if (!this.n && !this.o) {
            this.o = true;
            ArrayList arrayList = this.j;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((Runnable) obj).run();
            }
            if (this.e != null) {
                this.c.b();
            }
        }
    }
}
