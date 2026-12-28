package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class j5b {
    public final e a;
    public final long b;
    public final n41 c;
    public final h41 d;
    public final l41 e;
    public final n5b f;
    public int g;
    public long h;
    public ta i;
    public final ArrayList j = new ArrayList();
    public final HashSet k = new HashSet();
    public final long l = System.currentTimeMillis();
    public boolean m = true;
    public boolean n;
    public boolean o;
    public final i5b p;

    public j5b(e eVar, long j) {
        ?? r2 = new Runnable(this) {
            public final j5b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                j5b j5bVar = this.b;
                switch (b) {
                    case 0:
                        j5bVar.a();
                        return;
                    default:
                        if (!j5bVar.n && !j5bVar.o && j5bVar.m) {
                            j5bVar.n = true;
                            ta taVar = j5bVar.i;
                            if (taVar != null) {
                                taVar.a(j5bVar.k);
                            }
                            if (j5bVar.e != null) {
                                j5bVar.c.b();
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
        Context q = o5b.q(eVar);
        h41 h41Var = new h41(q, eVar.getResourceProvider());
        this.d = h41Var;
        h41Var.a.f(2131624238, 32, 32, null);
        ?? g41Var = new g41(q, eVar.getResourceProvider());
        this.f = g41Var;
        g41Var.b = 3000L;
        int i = aje.pj;
        wie resourceProvider = eVar.getResourceProvider();
        t6a t6aVar = new t6a((byte) 20);
        t6a t6aVar2 = new t6a((byte) 21);
        int P = cke.P(i, -1, 0, 0.0f, resourceProvider);
        t6aVar2.b(P, g41Var);
        wje w = cke.w(101, g41Var);
        w.c(i, -1, 0, 0.0f, resourceProvider);
        w.n = t6aVar;
        w.o = t6aVar2;
        w.m = false;
        w.g = P;
        l41 l41Var = new l41(eVar.getResourceProvider(), q, true, false);
        this.e = l41Var;
        l41Var.e(ki6.M0(2131744476, null));
        l41Var.b = new Runnable(this) {
            public final j5b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                j5b j5bVar = this.b;
                switch (b) {
                    case 0:
                        j5bVar.a();
                        return;
                    default:
                        if (!j5bVar.n && !j5bVar.o && j5bVar.m) {
                            j5bVar.n = true;
                            ta taVar = j5bVar.i;
                            if (taVar != null) {
                                taVar.a(j5bVar.k);
                            }
                            if (j5bVar.e != null) {
                                j5bVar.c.b();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        l41Var.addView((View) g41Var, nqh.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        l41Var.e.setPadding(nm.M(12.0f), nm.M(8.0f), nm.M(30.0f), nm.M(8.0f));
        h41Var.setButton(l41Var);
        n41 b = u41.b0(eVar).b(h41Var, -1);
        this.c = b;
        b.s = false;
        b.k(true);
        b.w = new Runnable(this) {
            public final j5b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r2;
                j5b j5bVar = this.b;
                switch (b2) {
                    case 0:
                        j5bVar.a();
                        return;
                    default:
                        if (!j5bVar.n && !j5bVar.o && j5bVar.m) {
                            j5bVar.n = true;
                            ta taVar = j5bVar.i;
                            if (taVar != null) {
                                taVar.a(j5bVar.k);
                            }
                            if (j5bVar.e != null) {
                                j5bVar.c.b();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        nm.r(r2);
        nm.i3(r2, 3000L);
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
