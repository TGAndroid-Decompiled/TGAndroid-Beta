package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class d2b {
    public final e a;
    public final long b;
    public final h31 c;
    public final b31 d;
    public final f31 e;
    public final h2b f;
    public int g;
    public long h;
    public ra i;
    public final ArrayList j = new ArrayList();
    public final HashSet k = new HashSet();
    public final long l = System.currentTimeMillis();
    public boolean m = true;
    public boolean n;
    public boolean o;
    public final c2b p;

    public d2b(e eVar, long j) {
        ?? r2 = new Runnable(this) {
            public final d2b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                d2b d2bVar = this.b;
                switch (b) {
                    case 0:
                        d2bVar.a();
                        return;
                    default:
                        if (!d2bVar.n && !d2bVar.o && d2bVar.m) {
                            d2bVar.n = true;
                            ra raVar = d2bVar.i;
                            if (raVar != null) {
                                raVar.a(d2bVar.k);
                            }
                            if (d2bVar.e != null) {
                                d2bVar.c.b();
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
        Context q = i2b.q(eVar);
        b31 b31Var = new b31(q, eVar.getResourceProvider());
        this.d = b31Var;
        b31Var.a.f(2131624223, 32, 32, null);
        ?? a31Var = new a31(q, eVar.getResourceProvider());
        this.f = a31Var;
        a31Var.b = 3000L;
        int i = ctb.xj;
        ysb resourceProvider = eVar.getResourceProvider();
        vka vkaVar = new vka((byte) 9);
        vka vkaVar2 = new vka((byte) 10);
        int P = aub.P(i, -1, 0, 0.0f, resourceProvider);
        vkaVar2.a(P, a31Var);
        utb w = aub.w(101, a31Var);
        w.c(i, -1, 0, 0.0f, resourceProvider);
        w.n = vkaVar;
        w.o = vkaVar2;
        w.m = false;
        w.g = P;
        f31 f31Var = new f31(eVar.getResourceProvider(), q, true, false);
        this.e = f31Var;
        f31Var.e(ve6.M0(2131744672, null));
        f31Var.b = new Runnable(this) {
            public final d2b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                d2b d2bVar = this.b;
                switch (b) {
                    case 0:
                        d2bVar.a();
                        return;
                    default:
                        if (!d2bVar.n && !d2bVar.o && d2bVar.m) {
                            d2bVar.n = true;
                            ra raVar = d2bVar.i;
                            if (raVar != null) {
                                raVar.a(d2bVar.k);
                            }
                            if (d2bVar.e != null) {
                                d2bVar.c.b();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        f31Var.addView((View) a31Var, uxe.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        f31Var.e.setPadding(gl.M(12.0f), gl.M(8.0f), gl.M(30.0f), gl.M(8.0f));
        b31Var.setButton(f31Var);
        h31 b = p31.b0(eVar).b(b31Var, -1);
        this.c = b;
        b.s = false;
        b.k(true);
        b.w = new Runnable(this) {
            public final d2b b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r2;
                d2b d2bVar = this.b;
                switch (b2) {
                    case 0:
                        d2bVar.a();
                        return;
                    default:
                        if (!d2bVar.n && !d2bVar.o && d2bVar.m) {
                            d2bVar.n = true;
                            ra raVar = d2bVar.i;
                            if (raVar != null) {
                                raVar.a(d2bVar.k);
                            }
                            if (d2bVar.e != null) {
                                d2bVar.c.b();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        gl.r(r2);
        gl.e3(r2, 3000L);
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
