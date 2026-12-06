package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class s4b {
    public final e a;
    public final long b;
    public final z31 c;
    public final t31 d;
    public final x31 e;
    public final w4b f;
    public int g;
    public long h;
    public ua i;
    public final ArrayList j = new ArrayList();
    public final HashSet k = new HashSet();
    public final long l = System.currentTimeMillis();
    public boolean m = true;
    public boolean n;
    public boolean o;
    public final r4b p;

    public s4b(e eVar, long j) {
        ?? r2 = new Runnable(this) {
            public final s4b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                s4b s4bVar = this.b;
                switch (b) {
                    case 0:
                        s4bVar.a();
                        return;
                    default:
                        if (!s4bVar.n && !s4bVar.o && s4bVar.m) {
                            s4bVar.n = true;
                            ua uaVar = s4bVar.i;
                            if (uaVar != null) {
                                uaVar.a(s4bVar.k);
                            }
                            if (s4bVar.e != null) {
                                s4bVar.c.b();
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
        Context q = x4b.q(eVar);
        t31 t31Var = new t31(q, eVar.getResourceProvider());
        this.d = t31Var;
        t31Var.a.f(2131624224, 32, 32, null);
        ?? s31Var = new s31(q, eVar.getResourceProvider());
        this.f = s31Var;
        s31Var.b = 3000L;
        int i = svb.vj;
        nvb resourceProvider = eVar.getResourceProvider();
        dma dmaVar = new dma((byte) 12);
        dma dmaVar2 = new dma((byte) 13);
        int P = qwb.P(i, -1, 0, 0.0f, resourceProvider);
        dmaVar2.e(P, s31Var);
        kwb w = qwb.w(101, s31Var);
        w.c(i, -1, 0, 0.0f, resourceProvider);
        w.n = dmaVar;
        w.o = dmaVar2;
        w.m = false;
        w.g = P;
        x31 x31Var = new x31(eVar.getResourceProvider(), q, true, false);
        this.e = x31Var;
        x31Var.e(fg6.M0(2131744622, null));
        x31Var.b = new Runnable(this) {
            public final s4b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                s4b s4bVar = this.b;
                switch (b) {
                    case 0:
                        s4bVar.a();
                        return;
                    default:
                        if (!s4bVar.n && !s4bVar.o && s4bVar.m) {
                            s4bVar.n = true;
                            ua uaVar = s4bVar.i;
                            if (uaVar != null) {
                                uaVar.a(s4bVar.k);
                            }
                            if (s4bVar.e != null) {
                                s4bVar.c.b();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        x31Var.addView((View) s31Var, n0f.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        x31Var.e.setPadding(ul.M(12.0f), ul.M(8.0f), ul.M(30.0f), ul.M(8.0f));
        t31Var.setButton(x31Var);
        z31 b = h41.b0(eVar).b(t31Var, -1);
        this.c = b;
        b.s = false;
        b.k(true);
        b.w = new Runnable(this) {
            public final s4b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r2;
                s4b s4bVar = this.b;
                switch (b2) {
                    case 0:
                        s4bVar.a();
                        return;
                    default:
                        if (!s4bVar.n && !s4bVar.o && s4bVar.m) {
                            s4bVar.n = true;
                            ua uaVar = s4bVar.i;
                            if (uaVar != null) {
                                uaVar.a(s4bVar.k);
                            }
                            if (s4bVar.e != null) {
                                s4bVar.c.b();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        ul.r(r2);
        ul.f3(r2, 3000L);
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
