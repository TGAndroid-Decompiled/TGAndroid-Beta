package defpackage;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class tgb {
    public final e a;
    public final long b;
    public final w51 c;
    public final q51 d;
    public final u51 e;
    public final xgb f;
    public int g;
    public long h;
    public va i;
    public final ArrayList j = new ArrayList();
    public final HashSet k = new HashSet();
    public final long l = System.currentTimeMillis();
    public boolean m = true;
    public boolean n;
    public boolean o;
    public final sgb p;

    public tgb(e eVar, long j) {
        ?? r2 = new Runnable(this) {
            public final tgb b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                tgb tgbVar = this.b;
                switch (b) {
                    case 0:
                        tgbVar.a();
                        return;
                    default:
                        if (!tgbVar.n && !tgbVar.o && tgbVar.m) {
                            tgbVar.n = true;
                            va vaVar = tgbVar.i;
                            if (vaVar != null) {
                                vaVar.a(tgbVar.k);
                            }
                            if (tgbVar.e != null) {
                                tgbVar.c.b();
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
        Context q = ygb.q(eVar);
        q51 q51Var = new q51(q, eVar.getResourceProvider());
        this.d = q51Var;
        q51Var.a.f(2131624238, 32, 32, null);
        ?? p51Var = new p51(q, eVar.getResourceProvider());
        this.f = p51Var;
        p51Var.b = 3000L;
        int i = l8c.pj;
        h8c resourceProvider = eVar.getResourceProvider();
        vga vgaVar = new vga((byte) 20);
        vga vgaVar2 = new vga((byte) 21);
        int P = n9c.P(i, -1, 0, 0.0f, resourceProvider);
        vgaVar2.d(P, p51Var);
        h9c w = n9c.w(101, p51Var);
        w.c(i, -1, 0, 0.0f, resourceProvider);
        w.n = vgaVar;
        w.o = vgaVar2;
        w.m = false;
        w.g = P;
        u51 u51Var = new u51(eVar.getResourceProvider(), q, true, false);
        this.e = u51Var;
        u51Var.e(xo6.M0(2131744473, null));
        u51Var.b = new Runnable(this) {
            public final tgb b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b = r2;
                tgb tgbVar = this.b;
                switch (b) {
                    case 0:
                        tgbVar.a();
                        return;
                    default:
                        if (!tgbVar.n && !tgbVar.o && tgbVar.m) {
                            tgbVar.n = true;
                            va vaVar = tgbVar.i;
                            if (vaVar != null) {
                                vaVar.a(tgbVar.k);
                            }
                            if (tgbVar.e != null) {
                                tgbVar.c.b();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        u51Var.addView((View) p51Var, mgf.d(20, 20.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
        u51Var.e.setPadding(cn.M(12.0f), cn.M(8.0f), cn.M(30.0f), cn.M(8.0f));
        q51Var.setButton(u51Var);
        w51 b = d61.b0(eVar).b(q51Var, -1);
        this.c = b;
        b.s = false;
        b.k(true);
        b.w = new Runnable(this) {
            public final tgb b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                byte b2 = r2;
                tgb tgbVar = this.b;
                switch (b2) {
                    case 0:
                        tgbVar.a();
                        return;
                    default:
                        if (!tgbVar.n && !tgbVar.o && tgbVar.m) {
                            tgbVar.n = true;
                            va vaVar = tgbVar.i;
                            if (vaVar != null) {
                                vaVar.a(tgbVar.k);
                            }
                            if (tgbVar.e != null) {
                                tgbVar.c.b();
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
