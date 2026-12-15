package defpackage;

import android.view.Surface;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;
public final class lg3 implements tqc {
    public final hpc a;
    public final ipc b;
    public final npc c;
    public final ArrayDeque d;
    public final xn4 e;
    public Surface f;
    public is4 g;
    public long h;
    public rqc i;
    public Executor j;
    public fpc k;

    public lg3(hpc hpcVar, ipc ipcVar, crb crbVar) {
        this.a = hpcVar;
        this.b = ipcVar;
        hpcVar.k = crbVar;
        xn4 xn4Var = new xn4(new ow2(hpcVar, (byte) 20));
        this.e = xn4Var;
        this.c = new npc(new vj2(this), hpcVar, ipcVar, xn4Var);
        this.d = new ArrayDeque();
        this.g = new is4(new hs4());
        this.h = -9223372036854775807L;
        this.i = rqc.C;
        this.j = new tc((byte) 2);
        this.k = new Object();
    }

    @Override
    public final boolean a() {
        npc npcVar = this.c;
        long j = npcVar.k;
        if (j != -9223372036854775807L && npcVar.j == j) {
            return true;
        }
        return false;
    }

    @Override
    public final Surface b() {
        Surface surface = this.f;
        surface.getClass();
        return surface;
    }

    @Override
    public final void c(float f) {
        this.a.g(f);
    }

    @Override
    public final void d(Surface surface, lwa lwaVar) {
        this.f = surface;
        this.a.f(surface);
    }

    @Override
    public final void e() {
        this.b.b();
        hpc hpcVar = this.a;
        hpcVar.d = false;
        hpcVar.h = -9223372036854775807L;
        mpc mpcVar = hpcVar.b;
        mpcVar.d = false;
        jpc jpcVar = mpcVar.c;
        if (jpcVar != null) {
            jpcVar.b();
        }
        mpcVar.a();
    }

    @Override
    public final void f() {
        this.b.b();
        this.a.d();
    }

    @Override
    public final void g(is4 is4Var, long j, int i, List list) {
        long j2;
        long j3;
        o7f.p(list.isEmpty());
        int i2 = is4Var.A;
        int i3 = is4Var.B;
        is4 is4Var2 = this.g;
        int i4 = is4Var2.A;
        npc npcVar = this.c;
        if (i2 != i4 || i3 != is4Var2.B) {
            ir irVar = npcVar.d;
            long j4 = npcVar.i;
            if (j4 == -9223372036854775807L) {
                j2 = 0;
            } else {
                j2 = j4 + 1;
            }
            irVar.b(j2, new uqc(i2, i3));
        }
        float f = is4Var.F;
        if (f != this.g.F) {
            xn4 xn4Var = this.e;
            xn4Var.f = f;
            xn4Var.a.c();
            xn4Var.b.c();
            xn4Var.c = false;
            xn4Var.d = -9223372036854775807L;
            xn4Var.e = 0;
            xn4Var.c();
        }
        this.g = is4Var;
        if (j != this.h) {
            if (npcVar.f.c == 0) {
                npcVar.b.e(i);
                npcVar.m = j;
            } else {
                ir irVar2 = npcVar.e;
                long j5 = npcVar.i;
                if (j5 == -9223372036854775807L) {
                    j3 = -4611686018427387904L;
                } else {
                    j3 = j5 + 1;
                }
                irVar2.b(j3, Long.valueOf(j));
            }
            this.h = j;
        }
    }

    @Override
    public final void h(long j) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void i() {
        npc npcVar = this.c;
        long j = npcVar.i;
        if (j == -9223372036854775807L) {
            j = Long.MIN_VALUE;
            npcVar.i = Long.MIN_VALUE;
            npcVar.j = Long.MIN_VALUE;
        }
        npcVar.k = j;
    }

    @Override
    public final void j(int i) {
        mpc mpcVar = this.a.b;
        if (mpcVar.i == i) {
            return;
        }
        mpcVar.i = i;
        mpcVar.c(true);
    }

    @Override
    public final void k() {
        this.f = null;
        this.a.f(null);
    }

    @Override
    public final boolean l(long j, tt6 tt6Var) {
        this.d.add(tt6Var);
        npc npcVar = this.c;
        lx4 lx4Var = npcVar.f;
        int i = lx4Var.c;
        long[] jArr = (long[]) lx4Var.e;
        if (i == jArr.length) {
            int length = jArr.length << 1;
            if (length >= 0) {
                ?? r5 = new long[length];
                int length2 = jArr.length;
                int i2 = lx4Var.a;
                int i3 = length2 - i2;
                System.arraycopy(jArr, i2, r5, 0, i3);
                System.arraycopy((long[]) lx4Var.e, 0, r5, i3, i2);
                lx4Var.a = 0;
                int i4 = lx4Var.c;
                lx4Var.b = i4 - 1;
                lx4Var.e = r5;
                lx4Var.d = length - 1;
                i = i4;
                jArr = r5;
            } else {
                vrb.a();
                return false;
            }
        }
        int i5 = (lx4Var.b + 1) & lx4Var.d;
        lx4Var.b = i5;
        jArr[i5] = j;
        lx4Var.c = i + 1;
        npcVar.i = j;
        npcVar.k = -9223372036854775807L;
        this.j.execute(new xf3(this, (byte) 1));
        return true;
    }

    @Override
    public final boolean m(is4 is4Var) {
        return true;
    }

    @Override
    public final void n(boolean z) {
        boolean z2;
        boolean z3 = false;
        if (z) {
            hpc hpcVar = this.a;
            hpcVar.b.b();
            hpcVar.f = -9223372036854775807L;
            hpcVar.e = Math.min(hpcVar.e, 1);
            hpcVar.h = -9223372036854775807L;
            hpcVar.m = false;
        }
        this.b.b();
        npc npcVar = this.c;
        ir irVar = npcVar.d;
        lx4 lx4Var = npcVar.f;
        lx4Var.a = 0;
        lx4Var.b = -1;
        lx4Var.c = 0;
        npcVar.i = -9223372036854775807L;
        npcVar.j = -9223372036854775807L;
        npcVar.k = -9223372036854775807L;
        ir irVar2 = npcVar.e;
        if (irVar2.s() > 0) {
            if (irVar2.s() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            o7f.f(z2);
            while (irVar2.s() > 1) {
                irVar2.l();
            }
            Object l = irVar2.l();
            l.getClass();
            npcVar.m = ((Long) l).longValue();
        }
        if (irVar.s() > 0) {
            if (irVar.s() > 0) {
                z3 = true;
            }
            o7f.f(z3);
            while (irVar.s() > 1) {
                irVar.l();
            }
            Object l2 = irVar.l();
            l2.getClass();
            irVar.b(0L, (uqc) l2);
        }
        this.d.clear();
    }

    @Override
    public final void o(List list) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void p(long j, long j2) {
        try {
            this.c.a(j, j2);
        } catch (d94 e) {
            throw new sqc(e, this.g);
        }
    }

    @Override
    public final void q(boolean z) {
        this.a.c(z);
    }

    @Override
    public final boolean r(boolean z) {
        return this.a.b(z);
    }

    @Override
    public final void s(fpc fpcVar) {
        this.k = fpcVar;
    }

    @Override
    public final void t() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void u(pd3 pd3Var) {
        this.i = pd3Var;
        this.j = mr3.a;
    }

    @Override
    public final boolean v() {
        return true;
    }

    @Override
    public final void w() {
        hpc hpcVar = this.a;
        if (hpcVar.e == 0) {
            hpcVar.e = 1;
        }
    }

    @Override
    public final void release() {
    }
}
