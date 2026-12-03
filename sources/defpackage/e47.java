package defpackage;

import android.os.Handler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public final class e47 {
    public final nl8 a;
    public final kc3 b;
    public final d94 f;
    public final dc3 i;
    public final smb j;
    public boolean l;
    public fqa k = new fqa();
    public final IdentityHashMap d = new IdentityHashMap();
    public final HashMap e = new HashMap();
    public final ArrayList c = new ArrayList();
    public final HashMap g = new HashMap();
    public final HashSet h = new HashSet();

    public e47(d94 d94Var, dc3 dc3Var, smb smbVar, nl8 nl8Var, kc3 kc3Var) {
        this.a = nl8Var;
        this.b = kc3Var;
        this.f = d94Var;
        this.i = dc3Var;
        this.j = smbVar;
    }

    public final wxb a(int i, ArrayList arrayList, fqa fqaVar) {
        if (!arrayList.isEmpty()) {
            this.k = fqaVar;
            for (int i2 = i; i2 < arrayList.size() + i; i2++) {
                d47 d47Var = (d47) arrayList.get(i2 - i);
                ArrayList arrayList2 = this.c;
                if (i2 > 0) {
                    d47 d47Var2 = (d47) arrayList2.get(i2 - 1);
                    d47Var.d = d47Var2.a.o.e.o() + d47Var2.d;
                    d47Var.e = false;
                    d47Var.c.clear();
                } else {
                    d47Var.d = 0;
                    d47Var.e = false;
                    d47Var.c.clear();
                }
                int o = d47Var.a.o.e.o();
                for (int i3 = i2; i3 < arrayList2.size(); i3++) {
                    ((d47) arrayList2.get(i3)).d += o;
                }
                arrayList2.add(i2, d47Var);
                this.e.put(d47Var.b, d47Var);
                if (this.l) {
                    e(d47Var);
                    if (this.d.isEmpty()) {
                        this.h.add(d47Var);
                    } else {
                        c47 c47Var = (c47) this.g.get(d47Var);
                        if (c47Var != null) {
                            c47Var.a.d(c47Var.b);
                        }
                    }
                }
            }
        }
        return b();
    }

    public final wxb b() {
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return wxb.a;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            d47 d47Var = (d47) arrayList.get(i2);
            d47Var.d = i;
            i += d47Var.a.o.e.o();
        }
        return new wl8(arrayList, this.k);
    }

    public final void c() {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            d47 d47Var = (d47) it.next();
            if (d47Var.c.isEmpty()) {
                c47 c47Var = (c47) this.g.get(d47Var);
                if (c47Var != null) {
                    c47Var.a.d(c47Var.b);
                }
                it.remove();
            }
        }
    }

    public final void d(d47 d47Var) {
        if (d47Var.e && d47Var.c.isEmpty()) {
            c47 c47Var = (c47) this.g.remove(d47Var);
            c47Var.getClass();
            b47 b47Var = c47Var.c;
            ph0 ph0Var = c47Var.a;
            ph0Var.p(c47Var.b);
            ph0Var.s(b47Var);
            ph0Var.r(b47Var);
            this.h.remove(d47Var);
        }
    }

    public final void e(d47 d47Var) {
        kp6 kp6Var = d47Var.a;
        ?? r1 = new s37() {
            @Override
            public final void a(ph0 ph0Var, wxb wxbVar) {
                smb smbVar = e47.this.f.h;
                smbVar.g(2);
                smbVar.h(22);
            }
        };
        b47 b47Var = new b47(this, d47Var);
        this.g.put(d47Var, new c47(kp6Var, r1, b47Var));
        Handler handler = new Handler(gic.z(), null);
        ?? obj = new Object();
        obj.a = handler;
        obj.b = b47Var;
        ((CopyOnWriteArrayList) kp6Var.c.d).add(obj);
        Handler handler2 = new Handler(gic.z(), null);
        CopyOnWriteArrayList copyOnWriteArrayList = kp6Var.d.c;
        ?? obj2 = new Object();
        obj2.a = handler2;
        obj2.b = b47Var;
        copyOnWriteArrayList.add(obj2);
        kp6Var.l(r1, this.a, this.b);
    }

    public final void f(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            ArrayList arrayList = this.c;
            d47 d47Var = (d47) arrayList.remove(i3);
            this.e.remove(d47Var.b);
            int i4 = -d47Var.a.o.e.o();
            for (int i5 = i3; i5 < arrayList.size(); i5++) {
                ((d47) arrayList.get(i5)).d += i4;
            }
            d47Var.e = true;
            if (this.l) {
                d(d47Var);
            }
        }
    }
}
