package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class veb {
    public final e a;
    public final long b;
    public final w41 c;
    public final q41 d;
    public final u41 e;
    public final zeb f;
    public int g;
    public long h;
    public va i;
    public final ArrayList j = new ArrayList();
    public final HashSet k = new HashSet();
    public final long l = System.currentTimeMillis();
    public boolean m = true;
    public boolean n;
    public boolean o;
    public final ueb p;

    public veb(e eVar, long j) {
        ?? r2 = new Runnable(this) {
            public final veb b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                veb vebVar = this.b;
                switch (b) {
                    case 0:
                        vebVar.a();
                        return;
                    default:
                        if (!vebVar.n && !vebVar.o && vebVar.m) {
                            vebVar.n = true;
                            va vaVar = vebVar.i;
                            if (vaVar != null) {
                                vaVar.a(vebVar.k);
                            }
                            if (vebVar.e != null) {
                                vebVar.c.b();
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
        Context q = afb.q(eVar);
        q41 q41Var = new q41(q, eVar.getResourceProvider());
        this.d = q41Var;
        q41Var.a.f(2131624237, 32, 32, null);
        ?? p41Var = new p41(q, eVar.getResourceProvider());
        this.f = p41Var;
        p41Var.b = 3000L;
        int i = j6c.pj;
        f6c resourceProvider = eVar.getResourceProvider();
        ffa ffaVar = new ffa((byte) 20);
        ffa ffaVar2 = new ffa((byte) 21);
        int P = m7c.P(i, -1, 0, 0.0f, resourceProvider);
        ffaVar2.d(P, p41Var);
        g7c w = m7c.w(101, p41Var);
        w.c(i, -1, 0, 0.0f, resourceProvider);
        w.n = ffaVar;
        w.o = ffaVar2;
        w.m = false;
        w.g = P;
        u41 u41Var = new u41(eVar.getResourceProvider(), q, true, false);
        this.e = u41Var;
        u41Var.e(on6.M0(2131744547, null));
        u41Var.b = new Runnable(this) {
            public final veb b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                veb vebVar = this.b;
                switch (b) {
                    case 0:
                        vebVar.a();
                        return;
                    default:
                        if (!vebVar.n && !vebVar.o && vebVar.m) {
                            vebVar.n = true;
                            va vaVar = vebVar.i;
                            if (vaVar != null) {
                                vaVar.a(vebVar.k);
                            }
                            if (vebVar.e != null) {
                                vebVar.c.b();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        u41Var.addView((View) p41Var, zdf.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        u41Var.e.setPadding(cm.M(12.0f), cm.M(8.0f), cm.M(30.0f), cm.M(8.0f));
        q41Var.setButton(u41Var);
        w41 b = d51.b0(eVar).b(q41Var, -1);
        this.c = b;
        b.s = false;
        b.k(true);
        b.w = new Runnable(this) {
            public final veb b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r2;
                veb vebVar = this.b;
                switch (b2) {
                    case 0:
                        vebVar.a();
                        return;
                    default:
                        if (!vebVar.n && !vebVar.o && vebVar.m) {
                            vebVar.n = true;
                            va vaVar = vebVar.i;
                            if (vaVar != null) {
                                vaVar.a(vebVar.k);
                            }
                            if (vebVar.e != null) {
                                vebVar.c.b();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        cm.r(r2);
        cm.g3(r2, 3000L);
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
