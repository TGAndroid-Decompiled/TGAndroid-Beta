package defpackage;

import android.os.Handler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public final class n67 {
    public final dp8 a;
    public final gd3 b;
    public final ba4 f;
    public final zc3 i;
    public final crb j;
    public boolean l;
    public aua k = new aua();
    public final IdentityHashMap d = new IdentityHashMap();
    public final HashMap e = new HashMap();
    public final ArrayList c = new ArrayList();
    public final HashMap g = new HashMap();
    public final HashSet h = new HashSet();

    public n67(ba4 ba4Var, zc3 zc3Var, crb crbVar, dp8 dp8Var, gd3 gd3Var) {
        this.a = dp8Var;
        this.b = gd3Var;
        this.f = ba4Var;
        this.i = zc3Var;
        this.j = crbVar;
    }

    public final j2c a(int i, ArrayList arrayList, aua auaVar) {
        if (!arrayList.isEmpty()) {
            this.k = auaVar;
            for (int i2 = i; i2 < arrayList.size() + i; i2++) {
                m67 m67Var = (m67) arrayList.get(i2 - i);
                ArrayList arrayList2 = this.c;
                if (i2 > 0) {
                    m67 m67Var2 = (m67) arrayList2.get(i2 - 1);
                    m67Var.d = m67Var2.a.o.e.o() + m67Var2.d;
                    m67Var.e = false;
                    m67Var.c.clear();
                } else {
                    m67Var.d = 0;
                    m67Var.e = false;
                    m67Var.c.clear();
                }
                int o = m67Var.a.o.e.o();
                for (int i3 = i2; i3 < arrayList2.size(); i3++) {
                    ((m67) arrayList2.get(i3)).d += o;
                }
                arrayList2.add(i2, m67Var);
                this.e.put(m67Var.b, m67Var);
                if (this.l) {
                    e(m67Var);
                    if (this.d.isEmpty()) {
                        this.h.add(m67Var);
                    } else {
                        l67 l67Var = (l67) this.g.get(m67Var);
                        if (l67Var != null) {
                            l67Var.a.d(l67Var.b);
                        }
                    }
                }
            }
        }
        return b();
    }

    public final j2c b() {
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return j2c.a;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            m67 m67Var = (m67) arrayList.get(i2);
            m67Var.d = i;
            i += m67Var.a.o.e.o();
        }
        return new mp8(arrayList, this.k);
    }

    public final void c() {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            m67 m67Var = (m67) it.next();
            if (m67Var.c.isEmpty()) {
                l67 l67Var = (l67) this.g.get(m67Var);
                if (l67Var != null) {
                    l67Var.a.d(l67Var.b);
                }
                it.remove();
            }
        }
    }

    public final void d(m67 m67Var) {
        if (m67Var.e && m67Var.c.isEmpty()) {
            l67 l67Var = (l67) this.g.remove(m67Var);
            l67Var.getClass();
            k67 k67Var = l67Var.c;
            bi0 bi0Var = l67Var.a;
            bi0Var.p(l67Var.b);
            bi0Var.s(k67Var);
            bi0Var.r(k67Var);
            this.h.remove(m67Var);
        }
    }

    public final void e(m67 m67Var) {
        fs6 fs6Var = m67Var.a;
        ?? r1 = new b67() {
            @Override
            public final void a(bi0 bi0Var, j2c j2cVar) {
                crb crbVar = n67.this.f.h;
                crbVar.g(2);
                crbVar.h(22);
            }
        };
        k67 k67Var = new k67(this, m67Var);
        this.g.put(m67Var, new l67(fs6Var, r1, k67Var));
        Handler handler = new Handler(pmc.z(), null);
        ?? obj = new Object();
        obj.a = handler;
        obj.b = k67Var;
        ((CopyOnWriteArrayList) fs6Var.c.d).add(obj);
        Handler handler2 = new Handler(pmc.z(), null);
        CopyOnWriteArrayList copyOnWriteArrayList = fs6Var.d.c;
        ?? obj2 = new Object();
        obj2.a = handler2;
        obj2.b = k67Var;
        copyOnWriteArrayList.add(obj2);
        fs6Var.l(r1, this.a, this.b);
    }

    public final void f(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            ArrayList arrayList = this.c;
            m67 m67Var = (m67) arrayList.remove(i3);
            this.e.remove(m67Var.b);
            int i4 = -m67Var.a.o.e.o();
            for (int i5 = i3; i5 < arrayList.size(); i5++) {
                ((m67) arrayList.get(i5)).d += i4;
            }
            m67Var.e = true;
            if (this.l) {
                d(m67Var);
            }
        }
    }
}
