package defpackage;

import android.content.Context;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.util.SparseArray;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
public final class ij3 implements p95 {
    public final hk3 a;
    public final yw7 b;
    public final us4 c;
    public final t63 d;
    public final fke e;
    public boolean g;
    public lq2 l;
    public EGLDisplay m;
    public EGLSurface n;
    public int o = -1;
    public final SparseArray f = new SparseArray();
    public final oqd h = new oqd(1, false);
    public final m25 i = new m25(1);
    public final m25 j = new m25(1);
    public ceh k = ceh.e;

    public ij3(Context context, us4 us4Var, ScheduledExecutorService scheduledExecutorService, hk3 hk3Var, yw7 yw7Var) {
        this.a = hk3Var;
        this.b = yw7Var;
        this.c = us4Var;
        this.d = new t63(context);
        fke fkeVar = new fke(scheduledExecutorService, false, new oq2(hk3Var, (byte) 21));
        this.e = fkeVar;
        fkeVar.f(new ej3(this, (byte) 2), true);
    }

    @Override
    public final void a(long j) {
        this.e.f(new dj3(this, j, (byte) 0), true);
    }

    public final synchronized tq9 b() {
        if (this.h.d() == 0) {
            vv4 vv4Var = t06.b;
            return tq9.e;
        }
        for (int i = 0; i < this.f.size(); i++) {
            if (((hj3) this.f.valueAt(i)).a.isEmpty()) {
                vv4 vv4Var2 = t06.b;
                return tq9.e;
            }
        }
        ?? m06Var = new m06(4);
        gj3 gj3Var = (gj3) ((hj3) this.f.get(this.o)).a.element();
        m06Var.c(gj3Var);
        for (int i2 = 0; i2 < this.f.size(); i2++) {
            if (this.f.keyAt(i2) != this.o) {
                hj3 hj3Var = (hj3) this.f.valueAt(i2);
                if (hj3Var.a.size() == 1 && !hj3Var.b) {
                    vv4 vv4Var3 = t06.b;
                    return tq9.e;
                }
                Iterator it = hj3Var.a.iterator();
                long j = Long.MAX_VALUE;
                gj3 gj3Var2 = null;
                while (it.hasNext()) {
                    gj3 gj3Var3 = (gj3) it.next();
                    long j2 = gj3Var3.b.b;
                    long abs = Math.abs(j2 - gj3Var.b.b);
                    if (abs < j) {
                        gj3Var2 = gj3Var3;
                        j = abs;
                    }
                    if (j2 > gj3Var.b.b || (!it.hasNext() && hj3Var.b)) {
                        gj3Var2.getClass();
                        m06Var.c(gj3Var2);
                        break;
                    }
                }
            }
        }
        tq9 g = m06Var.g();
        if (g.d != this.f.size()) {
            vv4 vv4Var4 = t06.b;
            return tq9.e;
        }
        return g;
    }

    public final synchronized void c() {
        tq9 b = b();
        if (b.isEmpty()) {
            return;
        }
        gj3 gj3Var = (gj3) b.get(this.o);
        u5g.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i2 < b.d) {
            o95 o95Var = ((gj3) b.get(i2)).b.a;
            w5b w5bVar = new w5b(o95Var.c, o95Var.d);
            int i4 = i3 + 1;
            int b2 = n06.b(objArr.length, i4);
            if (b2 > objArr.length) {
                objArr = Arrays.copyOf(objArr, b2);
            }
            objArr[i3] = w5bVar;
            i2++;
            i3 = i4;
        }
        ceh cehVar = this.k;
        tq9 o = t06.o(i3, objArr);
        cehVar.getClass();
        w5b w5bVar2 = (w5b) o.get(0);
        this.h.c(this.c, w5bVar2.a, w5bVar2.b);
        o95 f = this.h.f();
        long j = gj3Var.b.b;
        this.i.b(j);
        u5g.b(4, "initialCapacity");
        Object[] objArr2 = new Object[4];
        int i5 = 0;
        while (i < b.d) {
            f95 f95Var = new f95(((gj3) b.get(i)).b.a, ((gj3) b.get(i)).c);
            int i6 = i5 + 1;
            int b3 = n06.b(objArr2.length, i6);
            if (b3 > objArr2.length) {
                objArr2 = Arrays.copyOf(objArr2, b3);
            }
            objArr2[i5] = f95Var;
            i++;
            i5 = i6;
        }
        this.d.m(t06.o(i5, objArr2), f);
        this.j.b(ylf.j());
        bx7 bx7Var = this.b.a;
        i4h.q(!bx7Var.q);
        je3.c();
        bx7Var.i.add(new vvd(f, j));
        bx7Var.j.put(f.a, new zw7(this, j));
        bx7Var.b();
        hj3 hj3Var = (hj3) this.f.get(this.o);
        f(hj3Var, 1);
        d();
        if (this.g && hj3Var.a.isEmpty()) {
            this.a.B();
        }
    }

    public final synchronized void d() {
        for (int i = 0; i < this.f.size(); i++) {
            if (this.f.keyAt(i) != this.o) {
                e((hj3) this.f.valueAt(i));
            }
        }
    }

    public final synchronized void e(hj3 hj3Var) {
        final long j;
        int e;
        hj3 hj3Var2 = (hj3) this.f.get(this.o);
        if (hj3Var2.a.isEmpty() && hj3Var2.b) {
            f(hj3Var, hj3Var.a.size());
            return;
        }
        gj3 gj3Var = (gj3) hj3Var2.a.peek();
        if (gj3Var != null) {
            j = gj3Var.b.b;
        } else {
            j = -9223372036854775807L;
        }
        f76 f76Var = new f76(hj3Var.a, new n09() {
            @Override
            public final boolean apply(Object obj) {
                if (((gj3) obj).b.b <= j) {
                    return true;
                }
                return false;
            }
        });
        if (f76Var instanceof Collection) {
            e = ((Collection) f76Var).size();
        } else {
            Iterator it = f76Var.iterator();
            long j2 = 0;
            while (true) {
                g76 g76Var = (g76) it;
                if (!g76Var.hasNext()) {
                    break;
                }
                g76Var.next();
                j2++;
            }
            e = wxg.e(j2);
        }
        f(hj3Var, Math.max(e - 1, 0));
    }

    public final synchronized void f(hj3 hj3Var, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            gj3 gj3Var = (gj3) hj3Var.a.remove();
            gj3Var.a.a(gj3Var.b.b);
        }
    }
}
