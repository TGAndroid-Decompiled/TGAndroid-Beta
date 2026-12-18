package defpackage;

import android.content.Context;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.util.SparseArray;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
public final class mi3 implements m85 {
    public final kn4 a;
    public final rv7 b;
    public final lu4 c;
    public final re3 d;
    public final pyc e;
    public boolean g;
    public rp2 l;
    public EGLDisplay m;
    public EGLSurface n;
    public int o = -1;
    public final SparseArray f = new SparseArray();
    public final i5c h = new i5c(1, false);
    public final o15 i = new o15(1);
    public final o15 j = new o15(1);
    public jsf k = jsf.e;

    public mi3(Context context, lu4 lu4Var, ScheduledExecutorService scheduledExecutorService, kn4 kn4Var, rv7 rv7Var) {
        this.a = kn4Var;
        this.b = rv7Var;
        this.c = lu4Var;
        this.d = new re3(context);
        pyc pycVar = new pyc(scheduledExecutorService, false, new lz2(kn4Var, (byte) 18));
        this.e = pycVar;
        pycVar.f(new ii3(this, (byte) 2), true);
    }

    @Override
    public final void a(long j) {
        this.e.f(new hi3(this, j, (byte) 0), true);
    }

    public final synchronized hp9 b() {
        if (this.h.d() == 0) {
            xu4 xu4Var = uz5.b;
            return hp9.e;
        }
        for (int i = 0; i < this.f.size(); i++) {
            if (((li3) this.f.valueAt(i)).a.isEmpty()) {
                xu4 xu4Var2 = uz5.b;
                return hp9.e;
            }
        }
        ?? nz5Var = new nz5(4);
        ki3 ki3Var = (ki3) ((li3) this.f.get(this.o)).a.element();
        nz5Var.c(ki3Var);
        for (int i2 = 0; i2 < this.f.size(); i2++) {
            if (this.f.keyAt(i2) != this.o) {
                li3 li3Var = (li3) this.f.valueAt(i2);
                if (li3Var.a.size() == 1 && !li3Var.b) {
                    xu4 xu4Var3 = uz5.b;
                    return hp9.e;
                }
                Iterator it = li3Var.a.iterator();
                long j = Long.MAX_VALUE;
                ki3 ki3Var2 = null;
                while (it.hasNext()) {
                    ki3 ki3Var3 = (ki3) it.next();
                    long j2 = ki3Var3.b.b;
                    long abs = Math.abs(j2 - ki3Var.b.b);
                    if (abs < j) {
                        ki3Var2 = ki3Var3;
                        j = abs;
                    }
                    if (j2 > ki3Var.b.b || (!it.hasNext() && li3Var.b)) {
                        ki3Var2.getClass();
                        nz5Var.c(ki3Var2);
                        break;
                    }
                }
            }
        }
        hp9 g = nz5Var.g();
        if (g.d != this.f.size()) {
            xu4 xu4Var4 = uz5.b;
            return hp9.e;
        }
        return g;
    }

    public final synchronized void c() {
        hp9 b = b();
        if (b.isEmpty()) {
            return;
        }
        ki3 ki3Var = (ki3) b.get(this.o);
        sje.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i2 < b.d) {
            l85 l85Var = ((ki3) b.get(i2)).b.a;
            h4b h4bVar = new h4b(l85Var.c, l85Var.d);
            int i4 = i3 + 1;
            int b2 = oz5.b(objArr.length, i4);
            if (b2 > objArr.length) {
                objArr = Arrays.copyOf(objArr, b2);
            }
            objArr[i3] = h4bVar;
            i2++;
            i3 = i4;
        }
        jsf jsfVar = this.k;
        hp9 o = uz5.o(i3, objArr);
        jsfVar.getClass();
        h4b h4bVar2 = (h4b) o.get(0);
        this.h.c(this.c, h4bVar2.a, h4bVar2.b);
        l85 f = this.h.f();
        long j = ki3Var.b.b;
        this.i.b(j);
        sje.b(4, "initialCapacity");
        Object[] objArr2 = new Object[4];
        int i5 = 0;
        while (i < b.d) {
            c85 c85Var = new c85(((ki3) b.get(i)).b.a, ((ki3) b.get(i)).c);
            int i6 = i5 + 1;
            int b3 = oz5.b(objArr2.length, i6);
            if (b3 > objArr2.length) {
                objArr2 = Arrays.copyOf(objArr2, b3);
            }
            objArr2[i5] = c85Var;
            i++;
            i5 = i6;
        }
        this.d.o(uz5.o(i5, objArr2), f);
        this.j.b(c0e.j());
        uv7 uv7Var = this.b.a;
        nif.q(!uv7Var.q);
        nd3.c();
        uv7Var.i.add(new pac(f, j));
        uv7Var.j.put(f.a, new sv7(this, j));
        uv7Var.b();
        li3 li3Var = (li3) this.f.get(this.o);
        f(li3Var, 1);
        d();
        if (this.g && li3Var.a.isEmpty()) {
            this.a.t();
        }
    }

    public final synchronized void d() {
        for (int i = 0; i < this.f.size(); i++) {
            if (this.f.keyAt(i) != this.o) {
                e((li3) this.f.valueAt(i));
            }
        }
    }

    public final synchronized void e(li3 li3Var) {
        final long j;
        int e;
        li3 li3Var2 = (li3) this.f.get(this.o);
        if (li3Var2.a.isEmpty() && li3Var2.b) {
            f(li3Var, li3Var.a.size());
            return;
        }
        ki3 ki3Var = (ki3) li3Var2.a.peek();
        if (ki3Var != null) {
            j = ki3Var.b.b;
        } else {
            j = -9223372036854775807L;
        }
        f66 f66Var = new f66(li3Var.a, new dz8() {
            @Override
            public final boolean apply(Object obj) {
                if (((ki3) obj).b.b <= j) {
                    return true;
                }
                return false;
            }
        });
        if (f66Var instanceof Collection) {
            e = ((Collection) f66Var).size();
        } else {
            Iterator it = f66Var.iterator();
            long j2 = 0;
            while (true) {
                g66 g66Var = (g66) it;
                if (!g66Var.hasNext()) {
                    break;
                }
                g66Var.next();
                j2++;
            }
            e = bcf.e(j2);
        }
        f(li3Var, Math.max(e - 1, 0));
    }

    public final synchronized void f(li3 li3Var, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            ki3 ki3Var = (ki3) li3Var.a.remove();
            ki3Var.a.a(ki3Var.b.b);
        }
    }
}
