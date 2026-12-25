package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class ufb {
    public final e a;
    public final long b;
    public final u51 c;
    public final o51 d;
    public final s51 e;
    public final yfb f;
    public int g;
    public long h;
    public va i;
    public final ArrayList j = new ArrayList();
    public final HashSet k = new HashSet();
    public final long l = System.currentTimeMillis();
    public boolean m = true;
    public boolean n;
    public boolean o;
    public final tfb p;

    public ufb(e eVar, long j) {
        ?? r2 = new Runnable(this) {
            public final ufb b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                ufb ufbVar = this.b;
                switch (b) {
                    case 0:
                        ufbVar.a();
                        return;
                    default:
                        if (!ufbVar.n && !ufbVar.o && ufbVar.m) {
                            ufbVar.n = true;
                            va vaVar = ufbVar.i;
                            if (vaVar != null) {
                                vaVar.a(ufbVar.k);
                            }
                            if (ufbVar.e != null) {
                                ufbVar.c.b();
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
        Context q = zfb.q(eVar);
        o51 o51Var = new o51(q, eVar.getResourceProvider());
        this.d = o51Var;
        o51Var.a.f(2131624238, 32, 32, null);
        ?? n51Var = new n51(q, eVar.getResourceProvider());
        this.f = n51Var;
        n51Var.b = 3000L;
        int i = d7c.pj;
        z6c resourceProvider = eVar.getResourceProvider();
        wfa wfaVar = new wfa((byte) 20);
        wfa wfaVar2 = new wfa((byte) 21);
        int P = f8c.P(i, -1, 0, 0.0f, resourceProvider);
        wfaVar2.a(P, n51Var);
        z7c w = f8c.w(101, n51Var);
        w.c(i, -1, 0, 0.0f, resourceProvider);
        w.n = wfaVar;
        w.o = wfaVar2;
        w.m = false;
        w.g = P;
        s51 s51Var = new s51(eVar.getResourceProvider(), q, true, false);
        this.e = s51Var;
        s51Var.e(uo6.M0(2131744476, null));
        s51Var.b = new Runnable(this) {
            public final ufb b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                ufb ufbVar = this.b;
                switch (b) {
                    case 0:
                        ufbVar.a();
                        return;
                    default:
                        if (!ufbVar.n && !ufbVar.o && ufbVar.m) {
                            ufbVar.n = true;
                            va vaVar = ufbVar.i;
                            if (vaVar != null) {
                                vaVar.a(ufbVar.k);
                            }
                            if (ufbVar.e != null) {
                                ufbVar.c.b();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        s51Var.addView((View) n51Var, eff.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        s51Var.e.setPadding(cn.M(12.0f), cn.M(8.0f), cn.M(30.0f), cn.M(8.0f));
        o51Var.setButton(s51Var);
        u51 b = b61.b0(eVar).b(o51Var, -1);
        this.c = b;
        b.s = false;
        b.k(true);
        b.w = new Runnable(this) {
            public final ufb b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r2;
                ufb ufbVar = this.b;
                switch (b2) {
                    case 0:
                        ufbVar.a();
                        return;
                    default:
                        if (!ufbVar.n && !ufbVar.o && ufbVar.m) {
                            ufbVar.n = true;
                            va vaVar = ufbVar.i;
                            if (vaVar != null) {
                                vaVar.a(ufbVar.k);
                            }
                            if (ufbVar.e != null) {
                                ufbVar.c.b();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        cn.r(r2);
        cn.h3(r2, 3000L);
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
