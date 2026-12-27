package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class ngb {
    public final e a;
    public final long b;
    public final q51 c;
    public final k51 d;
    public final o51 e;
    public final rgb f;
    public int g;
    public long h;
    public va i;
    public final ArrayList j = new ArrayList();
    public final HashSet k = new HashSet();
    public final long l = System.currentTimeMillis();
    public boolean m = true;
    public boolean n;
    public boolean o;
    public final mgb p;

    public ngb(e eVar, long j) {
        ?? r2 = new Runnable(this) {
            public final ngb b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                ngb ngbVar = this.b;
                switch (b) {
                    case 0:
                        ngbVar.a();
                        return;
                    default:
                        if (!ngbVar.n && !ngbVar.o && ngbVar.m) {
                            ngbVar.n = true;
                            va vaVar = ngbVar.i;
                            if (vaVar != null) {
                                vaVar.a(ngbVar.k);
                            }
                            if (ngbVar.e != null) {
                                ngbVar.c.b();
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
        Context q = sgb.q(eVar);
        k51 k51Var = new k51(q, eVar.getResourceProvider());
        this.d = k51Var;
        k51Var.a.f(2131624238, 32, 32, null);
        ?? j51Var = new j51(q, eVar.getResourceProvider());
        this.f = j51Var;
        j51Var.b = 3000L;
        int i = ord.pj;
        krd resourceProvider = eVar.getResourceProvider();
        oga ogaVar = new oga((byte) 20);
        oga ogaVar2 = new oga((byte) 21);
        int P = qsd.P(i, -1, 0, 0.0f, resourceProvider);
        ogaVar2.d(P, j51Var);
        ksd w = qsd.w(101, j51Var);
        w.c(i, -1, 0, 0.0f, resourceProvider);
        w.n = ogaVar;
        w.o = ogaVar2;
        w.m = false;
        w.g = P;
        o51 o51Var = new o51(eVar.getResourceProvider(), q, true, false);
        this.e = o51Var;
        o51Var.e(qo6.M0(2131744476, null));
        o51Var.b = new Runnable(this) {
            public final ngb b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                ngb ngbVar = this.b;
                switch (b) {
                    case 0:
                        ngbVar.a();
                        return;
                    default:
                        if (!ngbVar.n && !ngbVar.o && ngbVar.m) {
                            ngbVar.n = true;
                            va vaVar = ngbVar.i;
                            if (vaVar != null) {
                                vaVar.a(ngbVar.k);
                            }
                            if (ngbVar.e != null) {
                                ngbVar.c.b();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        o51Var.addView((View) j51Var, tzg.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        o51Var.e.setPadding(an.M(12.0f), an.M(8.0f), an.M(30.0f), an.M(8.0f));
        k51Var.setButton(o51Var);
        q51 b = x51.b0(eVar).b(k51Var, -1);
        this.c = b;
        b.s = false;
        b.k(true);
        b.w = new Runnable(this) {
            public final ngb b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r2;
                ngb ngbVar = this.b;
                switch (b2) {
                    case 0:
                        ngbVar.a();
                        return;
                    default:
                        if (!ngbVar.n && !ngbVar.o && ngbVar.m) {
                            ngbVar.n = true;
                            va vaVar = ngbVar.i;
                            if (vaVar != null) {
                                vaVar.a(ngbVar.k);
                            }
                            if (ngbVar.e != null) {
                                ngbVar.c.b();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        an.r(r2);
        an.i3(r2, 3000L);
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
