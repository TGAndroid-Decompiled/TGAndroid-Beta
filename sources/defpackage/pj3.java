package defpackage;

import android.content.Context;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.util.SparseArray;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
public final class pj3 implements t95 {
    public final mo4 a;
    public final ow7 b;
    public final at4 c;
    public final z63 d;
    public final ozc e;
    public boolean g;
    public rq2 l;
    public EGLDisplay m;
    public EGLSurface n;
    public int o = -1;
    public final SparseArray f = new SparseArray();
    public final d6c h = new d6c(1, false);
    public final q25 i = new q25(1);
    public final q25 j = new q25(1);
    public ntf k = ntf.e;

    public pj3(Context context, at4 at4Var, ScheduledExecutorService scheduledExecutorService, mo4 mo4Var, ow7 ow7Var) {
        this.a = mo4Var;
        this.b = ow7Var;
        this.c = at4Var;
        this.d = new z63(context);
        ozc ozcVar = new ozc(scheduledExecutorService, false, new uq2(mo4Var, (byte) 21));
        this.e = ozcVar;
        ozcVar.f(new lj3(this, (byte) 2), true);
    }

    @Override
    public final void a(long j) {
        this.e.f(new kj3(this, j, (byte) 0), true);
    }

    public final synchronized zp9 b() {
        if (this.h.d() == 0) {
            zv4 zv4Var = x06.b;
            return zp9.e;
        }
        for (int i = 0; i < this.f.size(); i++) {
            if (((oj3) this.f.valueAt(i)).a.isEmpty()) {
                zv4 zv4Var2 = x06.b;
                return zp9.e;
            }
        }
        ?? q06Var = new q06(4);
        nj3 nj3Var = (nj3) ((oj3) this.f.get(this.o)).a.element();
        q06Var.c(nj3Var);
        for (int i2 = 0; i2 < this.f.size(); i2++) {
            if (this.f.keyAt(i2) != this.o) {
                oj3 oj3Var = (oj3) this.f.valueAt(i2);
                if (oj3Var.a.size() == 1 && !oj3Var.b) {
                    zv4 zv4Var3 = x06.b;
                    return zp9.e;
                }
                Iterator it = oj3Var.a.iterator();
                long j = Long.MAX_VALUE;
                nj3 nj3Var2 = null;
                while (it.hasNext()) {
                    nj3 nj3Var3 = (nj3) it.next();
                    long j2 = nj3Var3.b.b;
                    long abs = Math.abs(j2 - nj3Var.b.b);
                    if (abs < j) {
                        nj3Var2 = nj3Var3;
                        j = abs;
                    }
                    if (j2 > nj3Var.b.b || (!it.hasNext() && oj3Var.b)) {
                        nj3Var2.getClass();
                        q06Var.c(nj3Var2);
                        break;
                    }
                }
            }
        }
        zp9 g = q06Var.g();
        if (g.d != this.f.size()) {
            zv4 zv4Var4 = x06.b;
            return zp9.e;
        }
        return g;
    }

    public final synchronized void c() {
        zp9 b = b();
        if (b.isEmpty()) {
            return;
        }
        nj3 nj3Var = (nj3) b.get(this.o);
        fle.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i2 < b.d) {
            s95 s95Var = ((nj3) b.get(i2)).b.a;
            e5b e5bVar = new e5b(s95Var.c, s95Var.d);
            int i4 = i3 + 1;
            int b2 = r06.b(objArr.length, i4);
            if (b2 > objArr.length) {
                objArr = Arrays.copyOf(objArr, b2);
            }
            objArr[i3] = e5bVar;
            i2++;
            i3 = i4;
        }
        ntf ntfVar = this.k;
        zp9 o = x06.o(i3, objArr);
        ntfVar.getClass();
        e5b e5bVar2 = (e5b) o.get(0);
        this.h.c(this.c, e5bVar2.a, e5bVar2.b);
        s95 f = this.h.f();
        long j = nj3Var.b.b;
        this.i.b(j);
        fle.b(4, "initialCapacity");
        Object[] objArr2 = new Object[4];
        int i5 = 0;
        while (i < b.d) {
            j95 j95Var = new j95(((nj3) b.get(i)).b.a, ((nj3) b.get(i)).c);
            int i6 = i5 + 1;
            int b3 = r06.b(objArr2.length, i6);
            if (b3 > objArr2.length) {
                objArr2 = Arrays.copyOf(objArr2, b3);
            }
            objArr2[i5] = j95Var;
            i++;
            i5 = i6;
        }
        this.d.m(x06.o(i5, objArr2), f);
        this.j.b(i1e.j());
        rw7 rw7Var = this.b.a;
        tjf.q(!rw7Var.q);
        pe3.c();
        rw7Var.i.add(new gbc(f, j));
        rw7Var.j.put(f.a, new pw7(this, j));
        rw7Var.b();
        oj3 oj3Var = (oj3) this.f.get(this.o);
        f(oj3Var, 1);
        d();
        if (this.g && oj3Var.a.isEmpty()) {
            this.a.s();
        }
    }

    public final synchronized void d() {
        for (int i = 0; i < this.f.size(); i++) {
            if (this.f.keyAt(i) != this.o) {
                e((oj3) this.f.valueAt(i));
            }
        }
    }

    public final synchronized void e(oj3 oj3Var) {
        final long j;
        int e;
        oj3 oj3Var2 = (oj3) this.f.get(this.o);
        if (oj3Var2.a.isEmpty() && oj3Var2.b) {
            f(oj3Var, oj3Var.a.size());
            return;
        }
        nj3 nj3Var = (nj3) oj3Var2.a.peek();
        if (nj3Var != null) {
            j = nj3Var.b.b;
        } else {
            j = -9223372036854775807L;
        }
        k76 k76Var = new k76(oj3Var.a, new rz8() {
            @Override
            public final boolean apply(Object obj) {
                if (((nj3) obj).b.b <= j) {
                    return true;
                }
                return false;
            }
        });
        if (k76Var instanceof Collection) {
            e = ((Collection) k76Var).size();
        } else {
            Iterator it = k76Var.iterator();
            long j2 = 0;
            while (true) {
                l76 l76Var = (l76) it;
                if (!l76Var.hasNext()) {
                    break;
                }
                l76Var.next();
                j2++;
            }
            e = hdf.e(j2);
        }
        f(oj3Var, Math.max(e - 1, 0));
    }

    public final synchronized void f(oj3 oj3Var, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            nj3 nj3Var = (nj3) oj3Var.a.remove();
            nj3Var.a.a(nj3Var.b.b);
        }
    }
}
