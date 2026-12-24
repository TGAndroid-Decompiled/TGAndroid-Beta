package defpackage;

import android.content.Context;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.util.SparseArray;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
public final class rj3 implements v95 {
    public final oo4 a;
    public final cx7 b;
    public final ct4 c;
    public final b73 d;
    public final a1d e;
    public boolean g;
    public tq2 l;
    public EGLDisplay m;
    public EGLSurface n;
    public int o = -1;
    public final SparseArray f = new SparseArray();
    public final k7c h = new k7c(1, false);
    public final s25 i = new s25(1);
    public final s25 j = new s25(1);
    public wuf k = wuf.e;

    public rj3(Context context, ct4 ct4Var, ScheduledExecutorService scheduledExecutorService, oo4 oo4Var, cx7 cx7Var) {
        this.a = oo4Var;
        this.b = cx7Var;
        this.c = ct4Var;
        this.d = new b73(context);
        a1d a1dVar = new a1d(scheduledExecutorService, false, new wq2(oo4Var, (byte) 21));
        this.e = a1dVar;
        a1dVar.f(new nj3(this, (byte) 2), true);
    }

    @Override
    public final void a(long j) {
        this.e.f(new mj3(this, j, (byte) 0), true);
    }

    public final synchronized zq9 b() {
        if (this.h.d() == 0) {
            bw4 bw4Var = b16.b;
            return zq9.e;
        }
        for (int i = 0; i < this.f.size(); i++) {
            if (((qj3) this.f.valueAt(i)).a.isEmpty()) {
                bw4 bw4Var2 = b16.b;
                return zq9.e;
            }
        }
        ?? u06Var = new u06(4);
        pj3 pj3Var = (pj3) ((qj3) this.f.get(this.o)).a.element();
        u06Var.c(pj3Var);
        for (int i2 = 0; i2 < this.f.size(); i2++) {
            if (this.f.keyAt(i2) != this.o) {
                qj3 qj3Var = (qj3) this.f.valueAt(i2);
                if (qj3Var.a.size() == 1 && !qj3Var.b) {
                    bw4 bw4Var3 = b16.b;
                    return zq9.e;
                }
                Iterator it = qj3Var.a.iterator();
                long j = Long.MAX_VALUE;
                pj3 pj3Var2 = null;
                while (it.hasNext()) {
                    pj3 pj3Var3 = (pj3) it.next();
                    long j2 = pj3Var3.b.b;
                    long abs = Math.abs(j2 - pj3Var.b.b);
                    if (abs < j) {
                        pj3Var2 = pj3Var3;
                        j = abs;
                    }
                    if (j2 > pj3Var.b.b || (!it.hasNext() && qj3Var.b)) {
                        pj3Var2.getClass();
                        u06Var.c(pj3Var2);
                        break;
                    }
                }
            }
        }
        zq9 g = u06Var.g();
        if (g.d != this.f.size()) {
            bw4 bw4Var4 = b16.b;
            return zq9.e;
        }
        return g;
    }

    public final synchronized void c() {
        zq9 b = b();
        if (b.isEmpty()) {
            return;
        }
        pj3 pj3Var = (pj3) b.get(this.o);
        ime.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i2 < b.d) {
            u95 u95Var = ((pj3) b.get(i2)).b.a;
            d6b d6bVar = new d6b(u95Var.c, u95Var.d);
            int i4 = i3 + 1;
            int b2 = v06.b(objArr.length, i4);
            if (b2 > objArr.length) {
                objArr = Arrays.copyOf(objArr, b2);
            }
            objArr[i3] = d6bVar;
            i2++;
            i3 = i4;
        }
        wuf wufVar = this.k;
        zq9 o = b16.o(i3, objArr);
        wufVar.getClass();
        d6b d6bVar2 = (d6b) o.get(0);
        this.h.c(this.c, d6bVar2.a, d6bVar2.b);
        u95 f = this.h.f();
        long j = pj3Var.b.b;
        this.i.b(j);
        ime.b(4, "initialCapacity");
        Object[] objArr2 = new Object[4];
        int i5 = 0;
        while (i < b.d) {
            l95 l95Var = new l95(((pj3) b.get(i)).b.a, ((pj3) b.get(i)).c);
            int i6 = i5 + 1;
            int b3 = v06.b(objArr2.length, i6);
            if (b3 > objArr2.length) {
                objArr2 = Arrays.copyOf(objArr2, b3);
            }
            objArr2[i5] = l95Var;
            i++;
            i5 = i6;
        }
        this.d.m(b16.o(i5, objArr2), f);
        this.j.b(q2e.j());
        fx7 fx7Var = this.b.a;
        alf.q(!fx7Var.q);
        re3.c();
        fx7Var.i.add(new rcc(f, j));
        fx7Var.j.put(f.a, new dx7(this, j));
        fx7Var.b();
        qj3 qj3Var = (qj3) this.f.get(this.o);
        f(qj3Var, 1);
        d();
        if (this.g && qj3Var.a.isEmpty()) {
            this.a.s();
        }
    }

    public final synchronized void d() {
        for (int i = 0; i < this.f.size(); i++) {
            if (this.f.keyAt(i) != this.o) {
                e((qj3) this.f.valueAt(i));
            }
        }
    }

    public final synchronized void e(qj3 qj3Var) {
        final long j;
        int e;
        qj3 qj3Var2 = (qj3) this.f.get(this.o);
        if (qj3Var2.a.isEmpty() && qj3Var2.b) {
            f(qj3Var, qj3Var.a.size());
            return;
        }
        pj3 pj3Var = (pj3) qj3Var2.a.peek();
        if (pj3Var != null) {
            j = pj3Var.b.b;
        } else {
            j = -9223372036854775807L;
        }
        n76 n76Var = new n76(qj3Var.a, new q09() {
            @Override
            public final boolean apply(Object obj) {
                if (((pj3) obj).b.b <= j) {
                    return true;
                }
                return false;
            }
        });
        if (n76Var instanceof Collection) {
            e = ((Collection) n76Var).size();
        } else {
            Iterator it = n76Var.iterator();
            long j2 = 0;
            while (true) {
                o76 o76Var = (o76) it;
                if (!o76Var.hasNext()) {
                    break;
                }
                o76Var.next();
                j2++;
            }
            e = oef.e(j2);
        }
        f(qj3Var, Math.max(e - 1, 0));
    }

    public final synchronized void f(qj3 qj3Var, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            pj3 pj3Var = (pj3) qj3Var.a.remove();
            pj3Var.a.a(pj3Var.b.b);
        }
    }
}
