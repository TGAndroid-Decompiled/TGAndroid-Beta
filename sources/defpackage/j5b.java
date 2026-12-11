package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class j5b {
    public final e a;
    public final long b;
    public final e41 c;
    public final y31 d;
    public final c41 e;
    public final n5b f;
    public int g;
    public long h;
    public ua i;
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
                            ua uaVar = j5bVar.i;
                            if (uaVar != null) {
                                uaVar.a(j5bVar.k);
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
        y31 y31Var = new y31(q, eVar.getResourceProvider());
        this.d = y31Var;
        y31Var.a.f(2131624224, 32, 32, null);
        ?? x31Var = new x31(q, eVar.getResourceProvider());
        this.f = x31Var;
        x31Var.b = 3000L;
        int i = jwb.vj;
        ewb resourceProvider = eVar.getResourceProvider();
        sma smaVar = new sma((byte) 13);
        sma smaVar2 = new sma((byte) 14);
        int P = hxb.P(i, -1, 0, 0.0f, resourceProvider);
        smaVar2.c(P, x31Var);
        bxb w = hxb.w(101, x31Var);
        w.c(i, -1, 0, 0.0f, resourceProvider);
        w.n = smaVar;
        w.o = smaVar2;
        w.m = false;
        w.g = P;
        c41 c41Var = new c41(eVar.getResourceProvider(), q, true, false);
        this.e = c41Var;
        c41Var.e(jh6.M0(2131744599, null));
        c41Var.b = new Runnable(this) {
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
                            ua uaVar = j5bVar.i;
                            if (uaVar != null) {
                                uaVar.a(j5bVar.k);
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
        c41Var.addView((View) x31Var, b1f.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        c41Var.e.setPadding(am.M(12.0f), am.M(8.0f), am.M(30.0f), am.M(8.0f));
        y31Var.setButton(c41Var);
        e41 b = m41.b0(eVar).b(y31Var, -1);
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
                            ua uaVar = j5bVar.i;
                            if (uaVar != null) {
                                uaVar.a(j5bVar.k);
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
        am.r(r2);
        am.g3(r2, 3000L);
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
