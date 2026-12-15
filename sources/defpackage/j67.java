package defpackage;

import android.os.Handler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
public final class j67 {
    public final zo8 a;
    public final gd3 b;
    public final y94 f;
    public final zc3 i;
    public final rqb j;
    public boolean l;
    public wta k = new wta();
    public final IdentityHashMap d = new IdentityHashMap();
    public final HashMap e = new HashMap();
    public final ArrayList c = new ArrayList();
    public final HashMap g = new HashMap();
    public final HashSet h = new HashSet();

    public j67(y94 y94Var, zc3 zc3Var, rqb rqbVar, zo8 zo8Var, gd3 gd3Var) {
        this.a = zo8Var;
        this.b = gd3Var;
        this.f = y94Var;
        this.i = zc3Var;
        this.j = rqbVar;
    }

    public final a2c a(int i, ArrayList arrayList, wta wtaVar) {
        if (!arrayList.isEmpty()) {
            this.k = wtaVar;
            for (int i2 = i; i2 < arrayList.size() + i; i2++) {
                i67 i67Var = (i67) arrayList.get(i2 - i);
                ArrayList arrayList2 = this.c;
                if (i2 > 0) {
                    i67 i67Var2 = (i67) arrayList2.get(i2 - 1);
                    i67Var.d = i67Var2.a.o.e.o() + i67Var2.d;
                    i67Var.e = false;
                    i67Var.c.clear();
                } else {
                    i67Var.d = 0;
                    i67Var.e = false;
                    i67Var.c.clear();
                }
                int o = i67Var.a.o.e.o();
                for (int i3 = i2; i3 < arrayList2.size(); i3++) {
                    ((i67) arrayList2.get(i3)).d += o;
                }
                arrayList2.add(i2, i67Var);
                this.e.put(i67Var.b, i67Var);
                if (this.l) {
                    e(i67Var);
                    if (this.d.isEmpty()) {
                        this.h.add(i67Var);
                    } else {
                        h67 h67Var = (h67) this.g.get(i67Var);
                        if (h67Var != null) {
                            h67Var.a.d(h67Var.b);
                        }
                    }
                }
            }
        }
        return b();
    }

    public final a2c b() {
        ArrayList arrayList = this.c;
        if (arrayList.isEmpty()) {
            return a2c.a;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            i67 i67Var = (i67) arrayList.get(i2);
            i67Var.d = i;
            i += i67Var.a.o.e.o();
        }
        return new ip8(arrayList, this.k);
    }

    public final void c() {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            i67 i67Var = (i67) it.next();
            if (i67Var.c.isEmpty()) {
                h67 h67Var = (h67) this.g.get(i67Var);
                if (h67Var != null) {
                    h67Var.a.d(h67Var.b);
                }
                it.remove();
            }
        }
    }

    public final void d(i67 i67Var) {
        if (i67Var.e && i67Var.c.isEmpty()) {
            h67 h67Var = (h67) this.g.remove(i67Var);
            h67Var.getClass();
            g67 g67Var = h67Var.c;
            bi0 bi0Var = h67Var.a;
            bi0Var.p(h67Var.b);
            bi0Var.s(g67Var);
            bi0Var.r(g67Var);
            this.h.remove(i67Var);
        }
    }

    public final void e(i67 i67Var) {
        cs6 cs6Var = i67Var.a;
        ?? r1 = new x57() {
            @Override
            public final void a(bi0 bi0Var, a2c a2cVar) {
                rqb rqbVar = j67.this.f.h;
                rqbVar.g(2);
                rqbVar.h(22);
            }
        };
        g67 g67Var = new g67(this, i67Var);
        this.g.put(i67Var, new h67(cs6Var, r1, g67Var));
        Handler handler = new Handler(gmc.z(), null);
        ?? obj = new Object();
        obj.a = handler;
        obj.b = g67Var;
        ((CopyOnWriteArrayList) cs6Var.c.d).add(obj);
        Handler handler2 = new Handler(gmc.z(), null);
        CopyOnWriteArrayList copyOnWriteArrayList = cs6Var.d.c;
        ?? obj2 = new Object();
        obj2.a = handler2;
        obj2.b = g67Var;
        copyOnWriteArrayList.add(obj2);
        cs6Var.l(r1, this.a, this.b);
    }

    public final void f(int i, int i2) {
        for (int i3 = i2 - 1; i3 >= i; i3--) {
            ArrayList arrayList = this.c;
            i67 i67Var = (i67) arrayList.remove(i3);
            this.e.remove(i67Var.b);
            int i4 = -i67Var.a.o.e.o();
            for (int i5 = i3; i5 < arrayList.size(); i5++) {
                ((i67) arrayList.get(i5)).d += i4;
            }
            i67Var.e = true;
            if (this.l) {
                d(i67Var);
            }
        }
    }
}
