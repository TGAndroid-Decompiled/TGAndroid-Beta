package defpackage;

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
public final class hl8 implements cnf {
    public static final mc B = new mc((byte) 2);
    public int A;
    public final Context a;
    public final wm7 b;
    public final SparseArray c;
    public final boolean d;
    public final kf3 e;
    public final cl8 f;
    public final xjb g;
    public final CopyOnWriteArraySet h;
    public final long i;
    public final vmf j;
    public wr k = new wr();
    public qq4 l;
    public final rfi m;
    public final wd9 n;
    public zjb o;
    public dnf p;
    public jmf q;
    public long r;
    public int s;
    public Pair t;
    public int u;
    public byte v;
    public long w;
    public long x;
    public boolean y;
    public int z;

    public hl8(no3 no3Var) {
        long j;
        this.a = (Context) no3Var.d;
        wm7 wm7Var = (wm7) no3Var.f;
        wm7Var.getClass();
        this.b = wm7Var;
        this.c = new SparseArray();
        mp4 mp4Var = vr5.b;
        this.n = wd9.e;
        this.m = rfi.d;
        this.d = no3Var.a;
        xjb xjbVar = (xjb) no3Var.g;
        this.g = xjbVar;
        long j2 = no3Var.c;
        if (j2 != -9223372036854775807L) {
            j = -j2;
        } else {
            j = -9223372036854775807L;
        }
        this.i = j;
        vmf vmfVar = (vmf) no3Var.h;
        this.j = vmfVar;
        this.e = new kf3((umf) no3Var.e, vmfVar, xjbVar);
        this.f = new cl8(this);
        this.h = new CopyOnWriteArraySet();
        this.l = new qq4(new pq4());
        this.r = -9223372036854775807L;
        this.w = -9223372036854775807L;
        this.x = -9223372036854775807L;
        this.z = -1;
        this.v = (byte) 0;
    }

    @Override
    public final void a(long j) {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            ((el8) it.next()).getClass();
        }
    }

    public final void b(boolean z) {
        wr wrVar;
        if (this.v == 1) {
            this.u++;
            this.e.n(z);
            while (true) {
                int u = this.k.u();
                wrVar = this.k;
                if (u <= 1) {
                    break;
                }
                wrVar.m();
            }
            if (wrVar.u() == 1) {
                gl8 gl8Var = (gl8) this.k.m();
                gl8Var.getClass();
                this.r = gl8Var.a;
                this.s = gl8Var.b;
                e();
            }
            this.w = -9223372036854775807L;
            if (z) {
                this.x = -9223372036854775807L;
                this.y = false;
            }
            zjb zjbVar = this.o;
            zjbVar.getClass();
            zjbVar.f(new ke8(this, (byte) 19));
        }
    }

    public final void c(Surface surface, int i, int i2) {
        dnf dnfVar = this.p;
        if (dnfVar == null) {
            return;
        }
        kf3 kf3Var = this.e;
        if (surface != null) {
            dnfVar.q(new xib(surface, i, i2, 0, false));
            kf3Var.f(surface, new ypa(i, i2));
            return;
        }
        dnfVar.q(null);
        kf3Var.l();
    }

    @Override
    public final void d(kmf kmfVar) {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            el8 el8Var = (el8) it.next();
            el8Var.i.execute(new ky7(el8Var, el8Var.h, kmfVar, (byte) 21));
        }
    }

    public final void e() {
        qq4 qq4Var = this.l;
        long j = this.r;
        int i = this.s;
        mp4 mp4Var = vr5.b;
        this.e.u(i, j, qq4Var, wd9.e);
    }

    @Override
    public final void g(int i, int i2) {
        pq4 a = this.l.a();
        a.z = i;
        a.A = i2;
        this.l = new qq4(a);
        e();
    }

    @Override
    public final void h(long j, boolean z) {
        if (this.u <= 0) {
            Iterator it = this.h.iterator();
            while (it.hasNext()) {
                el8 el8Var = (el8) it.next();
                el8Var.i.execute(new dl8(el8Var.h, (byte) 0));
            }
            if (z) {
                jmf jmfVar = this.q;
                if (jmfVar != null) {
                    jmfVar.a(j, -9223372036854775807L, this.l, null);
                    return;
                }
                return;
            }
            this.w = j;
            gl8 gl8Var = (gl8) this.k.n(j);
            if (gl8Var != null) {
                this.r = gl8Var.a;
                this.s = gl8Var.b;
                e();
            }
            cl8 cl8Var = this.f;
            kf3 kf3Var = this.e;
            kf3Var.g(j, cl8Var);
            long j2 = this.x;
            if (j2 != -9223372036854775807L && j >= j2) {
                kf3Var.b();
                this.y = true;
            }
        }
    }

    @Override
    public final void k(float f) {
        pq4 a = this.l.a();
        a.a(f);
        this.l = new qq4(a);
        e();
    }
}
