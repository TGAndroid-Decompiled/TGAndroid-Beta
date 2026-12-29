package defpackage;

import android.content.Context;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.util.SparseArray;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
public final class og3 implements o55 {
    public final cf3 a;
    public final zq7 b;
    public final kf4 c;
    public final cl2 d;
    public final mef e;
    public boolean g;
    public xn2 l;
    public EGLDisplay m;
    public EGLSurface n;
    public int o = -1;
    public final SparseArray f = new SparseArray();
    public final yke h = new yke(1, false);
    public final ny4 i = new ny4(1);
    public final ny4 j = new ny4(1);
    public d8i k = d8i.e;

    public og3(Context context, kf4 kf4Var, ScheduledExecutorService scheduledExecutorService, cf3 cf3Var, zq7 zq7Var) {
        this.a = cf3Var;
        this.b = zq7Var;
        this.c = kf4Var;
        this.d = new cl2(context);
        mef mefVar = new mef(scheduledExecutorService, false, new ao2(cf3Var, (byte) 21));
        this.e = mefVar;
        mefVar.f(new kg3(this, (byte) 2), true);
    }

    @Override
    public final void a(long j) {
        this.e.f(new jg3(this, j, (byte) 0), true);
    }

    public final synchronized gj9 b() {
        if (this.h.d() == 0) {
            yr4 yr4Var = fv5.b;
            return gj9.e;
        }
        for (int i = 0; i < this.f.size(); i++) {
            if (((ng3) this.f.valueAt(i)).a.isEmpty()) {
                yr4 yr4Var2 = fv5.b;
                return gj9.e;
            }
        }
        ?? yu5Var = new yu5(4);
        mg3 mg3Var = (mg3) ((ng3) this.f.get(this.o)).a.element();
        yu5Var.c(mg3Var);
        for (int i2 = 0; i2 < this.f.size(); i2++) {
            if (this.f.keyAt(i2) != this.o) {
                ng3 ng3Var = (ng3) this.f.valueAt(i2);
                if (ng3Var.a.size() == 1 && !ng3Var.b) {
                    yr4 yr4Var3 = fv5.b;
                    return gj9.e;
                }
                Iterator it = ng3Var.a.iterator();
                long j = Long.MAX_VALUE;
                mg3 mg3Var2 = null;
                while (it.hasNext()) {
                    mg3 mg3Var3 = (mg3) it.next();
                    long j2 = mg3Var3.b.b;
                    long abs = Math.abs(j2 - mg3Var.b.b);
                    if (abs < j) {
                        mg3Var2 = mg3Var3;
                        j = abs;
                    }
                    if (j2 > mg3Var.b.b || (!it.hasNext() && ng3Var.b)) {
                        mg3Var2.getClass();
                        yu5Var.c(mg3Var2);
                        break;
                    }
                }
            }
        }
        gj9 g = yu5Var.g();
        if (g.d != this.f.size()) {
            yr4 yr4Var4 = fv5.b;
            return gj9.e;
        }
        return g;
    }

    public final synchronized void c() {
        gj9 b = b();
        if (b.isEmpty()) {
            return;
        }
        mg3 mg3Var = (mg3) b.get(this.o);
        seh.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i2 < b.d) {
            n55 n55Var = ((mg3) b.get(i2)).b.a;
            pwa pwaVar = new pwa(n55Var.c, n55Var.d);
            int i4 = i3 + 1;
            int b2 = zu5.b(objArr.length, i4);
            if (b2 > objArr.length) {
                objArr = Arrays.copyOf(objArr, b2);
            }
            objArr[i3] = pwaVar;
            i2++;
            i3 = i4;
        }
        d8i d8iVar = this.k;
        gj9 o = fv5.o(i3, objArr);
        d8iVar.getClass();
        pwa pwaVar2 = (pwa) o.get(0);
        this.h.c(this.c, pwaVar2.a, pwaVar2.b);
        n55 f = this.h.f();
        long j = mg3Var.b.b;
        this.i.b(j);
        seh.b(4, "initialCapacity");
        Object[] objArr2 = new Object[4];
        int i5 = 0;
        while (i < b.d) {
            e55 e55Var = new e55(((mg3) b.get(i)).b.a, ((mg3) b.get(i)).c);
            int i6 = i5 + 1;
            int b3 = zu5.b(objArr2.length, i6);
            if (b3 > objArr2.length) {
                objArr2 = Arrays.copyOf(objArr2, b3);
            }
            objArr2[i5] = e55Var;
            i++;
            i5 = i6;
        }
        this.d.m(fv5.o(i5, objArr2), f);
        this.j.b(agg.j());
        cr7 cr7Var = this.b.a;
        wyh.q(!cr7Var.q);
        nb3.c();
        cr7Var.i.add(new ype(f, j));
        cr7Var.j.put(f.a, new ar7(this, j));
        cr7Var.b();
        ng3 ng3Var = (ng3) this.f.get(this.o);
        f(ng3Var, 1);
        d();
        if (this.g && ng3Var.a.isEmpty()) {
            this.a.s();
        }
    }

    public final synchronized void d() {
        for (int i = 0; i < this.f.size(); i++) {
            if (this.f.keyAt(i) != this.o) {
                e((ng3) this.f.valueAt(i));
            }
        }
    }

    public final synchronized void e(ng3 ng3Var) {
        final long j;
        int e;
        ng3 ng3Var2 = (ng3) this.f.get(this.o);
        if (ng3Var2.a.isEmpty() && ng3Var2.b) {
            f(ng3Var, ng3Var.a.size());
            return;
        }
        mg3 mg3Var = (mg3) ng3Var2.a.peek();
        if (mg3Var != null) {
            j = mg3Var.b.b;
        } else {
            j = -9223372036854775807L;
        }
        o16 o16Var = new o16(ng3Var.a, new ut8() {
            @Override
            public final boolean apply(Object obj) {
                if (((mg3) obj).b.b <= j) {
                    return true;
                }
                return false;
            }
        });
        if (o16Var instanceof Collection) {
            e = ((Collection) o16Var).size();
        } else {
            Iterator it = o16Var.iterator();
            long j2 = 0;
            while (true) {
                p16 p16Var = (p16) it;
                if (!p16Var.hasNext()) {
                    break;
                }
                p16Var.next();
                j2++;
            }
            e = xsh.e(j2);
        }
        f(ng3Var, Math.max(e - 1, 0));
    }

    public final synchronized void f(ng3 ng3Var, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            mg3 mg3Var = (mg3) ng3Var.a.remove();
            mg3Var.a.a(mg3Var.b.b);
        }
    }
}
