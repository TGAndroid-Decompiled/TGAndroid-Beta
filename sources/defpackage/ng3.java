package defpackage;

import android.content.Context;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.util.SparseArray;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ScheduledExecutorService;
public final class ng3 implements n55 {
    public final bf3 a;
    public final up7 b;
    public final jf4 c;
    public final bl2 d;
    public final qaf e;
    public boolean g;
    public wn2 l;
    public EGLDisplay m;
    public EGLSurface n;
    public int o = -1;
    public final SparseArray f = new SparseArray();
    public final aie h = new aie(1, false);
    public final my4 i = new my4(1);
    public final my4 j = new my4(1);
    public k4i k = k4i.e;

    public ng3(Context context, jf4 jf4Var, ScheduledExecutorService scheduledExecutorService, bf3 bf3Var, up7 up7Var) {
        this.a = bf3Var;
        this.b = up7Var;
        this.c = jf4Var;
        this.d = new bl2(context);
        qaf qafVar = new qaf(scheduledExecutorService, false, new zn2(bf3Var, (byte) 21));
        this.e = qafVar;
        qafVar.f(new jg3(this, (byte) 2), true);
    }

    @Override
    public final void a(long j) {
        this.e.f(new ig3(this, j, (byte) 0), true);
    }

    public final synchronized oh9 b() {
        if (this.h.d() == 0) {
            xr4 xr4Var = dv5.b;
            return oh9.e;
        }
        for (int i = 0; i < this.f.size(); i++) {
            if (((mg3) this.f.valueAt(i)).a.isEmpty()) {
                xr4 xr4Var2 = dv5.b;
                return oh9.e;
            }
        }
        ?? wu5Var = new wu5(4);
        lg3 lg3Var = (lg3) ((mg3) this.f.get(this.o)).a.element();
        wu5Var.c(lg3Var);
        for (int i2 = 0; i2 < this.f.size(); i2++) {
            if (this.f.keyAt(i2) != this.o) {
                mg3 mg3Var = (mg3) this.f.valueAt(i2);
                if (mg3Var.a.size() == 1 && !mg3Var.b) {
                    xr4 xr4Var3 = dv5.b;
                    return oh9.e;
                }
                Iterator it = mg3Var.a.iterator();
                long j = Long.MAX_VALUE;
                lg3 lg3Var2 = null;
                while (it.hasNext()) {
                    lg3 lg3Var3 = (lg3) it.next();
                    long j2 = lg3Var3.b.b;
                    long abs = Math.abs(j2 - lg3Var.b.b);
                    if (abs < j) {
                        lg3Var2 = lg3Var3;
                        j = abs;
                    }
                    if (j2 > lg3Var.b.b || (!it.hasNext() && mg3Var.b)) {
                        lg3Var2.getClass();
                        wu5Var.c(lg3Var2);
                        break;
                    }
                }
            }
        }
        oh9 g = wu5Var.g();
        if (g.d != this.f.size()) {
            xr4 xr4Var4 = dv5.b;
            return oh9.e;
        }
        return g;
    }

    public final synchronized void c() {
        oh9 b = b();
        if (b.isEmpty()) {
            return;
        }
        lg3 lg3Var = (lg3) b.get(this.o);
        ebh.b(4, "initialCapacity");
        Object[] objArr = new Object[4];
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (i2 < b.d) {
            m55 m55Var = ((lg3) b.get(i2)).b.a;
            vua vuaVar = new vua(m55Var.c, m55Var.d);
            int i4 = i3 + 1;
            int b2 = xu5.b(objArr.length, i4);
            if (b2 > objArr.length) {
                objArr = Arrays.copyOf(objArr, b2);
            }
            objArr[i3] = vuaVar;
            i2++;
            i3 = i4;
        }
        k4i k4iVar = this.k;
        oh9 o = dv5.o(i3, objArr);
        k4iVar.getClass();
        vua vuaVar2 = (vua) o.get(0);
        this.h.c(this.c, vuaVar2.a, vuaVar2.b);
        m55 f = this.h.f();
        long j = lg3Var.b.b;
        this.i.b(j);
        ebh.b(4, "initialCapacity");
        Object[] objArr2 = new Object[4];
        int i5 = 0;
        while (i < b.d) {
            d55 d55Var = new d55(((lg3) b.get(i)).b.a, ((lg3) b.get(i)).c);
            int i6 = i5 + 1;
            int b3 = xu5.b(objArr2.length, i6);
            if (b3 > objArr2.length) {
                objArr2 = Arrays.copyOf(objArr2, b3);
            }
            objArr2[i5] = d55Var;
            i++;
            i5 = i6;
        }
        this.d.m(dv5.o(i5, objArr2), f);
        this.j.b(ncg.j());
        xp7 xp7Var = this.b.a;
        evh.q(!xp7Var.q);
        mb3.c();
        xp7Var.i.add(new xme(f, j));
        xp7Var.j.put(f.a, new vp7(this, j));
        xp7Var.b();
        mg3 mg3Var = (mg3) this.f.get(this.o);
        f(mg3Var, 1);
        d();
        if (this.g && mg3Var.a.isEmpty()) {
            this.a.s();
        }
    }

    public final synchronized void d() {
        for (int i = 0; i < this.f.size(); i++) {
            if (this.f.keyAt(i) != this.o) {
                e((mg3) this.f.valueAt(i));
            }
        }
    }

    public final synchronized void e(mg3 mg3Var) {
        final long j;
        int e;
        mg3 mg3Var2 = (mg3) this.f.get(this.o);
        if (mg3Var2.a.isEmpty() && mg3Var2.b) {
            f(mg3Var, mg3Var.a.size());
            return;
        }
        lg3 lg3Var = (lg3) mg3Var2.a.peek();
        if (lg3Var != null) {
            j = lg3Var.b.b;
        } else {
            j = -9223372036854775807L;
        }
        n16 n16Var = new n16(mg3Var.a, new cs8() {
            @Override
            public final boolean apply(Object obj) {
                if (((lg3) obj).b.b <= j) {
                    return true;
                }
                return false;
            }
        });
        if (n16Var instanceof Collection) {
            e = ((Collection) n16Var).size();
        } else {
            Iterator it = n16Var.iterator();
            long j2 = 0;
            while (true) {
                o16 o16Var = (o16) it;
                if (!o16Var.hasNext()) {
                    break;
                }
                o16Var.next();
                j2++;
            }
            e = eph.e(j2);
        }
        f(mg3Var, Math.max(e - 1, 0));
    }

    public final synchronized void f(mg3 mg3Var, int i) {
        for (int i2 = 0; i2 < i; i2++) {
            lg3 lg3Var = (lg3) mg3Var.a.remove();
            lg3Var.a.a(lg3Var.b.b);
        }
    }
}
