package defpackage;

import android.content.Context;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
public final class bq8 implements zef {
    public static final lc B = new lc((byte) 2);
    public int A;
    public final Context a;
    public final br7 b;
    public final SparseArray c;
    public final boolean d;
    public final bh3 e;
    public final wp8 f;
    public final irb g;
    public final CopyOnWriteArraySet h;
    public final long i;
    public final sef j;
    public ur k = new ur();
    public et4 l;
    public final d8i m;
    public final gj9 n;
    public krb o;
    public aff p;
    public gef q;
    public long r;
    public int s;
    public Pair t;
    public int u;
    public byte v;
    public long w;
    public long x;
    public boolean y;
    public int z;

    public bq8(dq3 dq3Var) {
        long j;
        this.a = (Context) dq3Var.d;
        br7 br7Var = (br7) dq3Var.f;
        br7Var.getClass();
        this.b = br7Var;
        this.c = new SparseArray();
        yr4 yr4Var = fv5.b;
        this.n = gj9.e;
        this.m = d8i.e;
        this.d = dq3Var.a;
        irb irbVar = (irb) dq3Var.g;
        this.g = irbVar;
        long j2 = dq3Var.c;
        if (j2 != -9223372036854775807L) {
            j = -j2;
        } else {
            j = -9223372036854775807L;
        }
        this.i = j;
        sef sefVar = (sef) dq3Var.h;
        this.j = sefVar;
        this.e = new bh3((ref) dq3Var.e, sefVar, irbVar);
        this.f = new wp8(this);
        this.h = new CopyOnWriteArraySet();
        this.l = new et4(new dt4());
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
            ((yp8) it.next()).getClass();
        }
    }

    public final void b(boolean z) {
        ur urVar;
        if (this.v == 1) {
            this.u++;
            this.e.o(z);
            while (true) {
                int u = this.k.u();
                urVar = this.k;
                if (u <= 1) {
                    break;
                }
                urVar.m();
            }
            if (urVar.u() == 1) {
                aq8 aq8Var = (aq8) this.k.m();
                aq8Var.getClass();
                this.r = aq8Var.a;
                this.s = aq8Var.b;
                e();
            }
            this.w = -9223372036854775807L;
            if (z) {
                this.x = -9223372036854775807L;
                this.y = false;
            }
            krb krbVar = this.o;
            krbVar.getClass();
            krbVar.f(new zh8(this, (byte) 22));
        }
    }

    public final void c(Surface surface, int i, int i2) {
        aff affVar = this.p;
        if (affVar == null) {
            return;
        }
        bh3 bh3Var = this.e;
        if (surface != null) {
            affVar.p(new iqb(surface, i, i2, 0, false));
            bh3Var.f(surface, new pwa(i, i2));
            return;
        }
        affVar.p(null);
        bh3Var.m();
    }

    @Override
    public final void d(hef hefVar) {
        Iterator it = this.h.iterator();
        while (it.hasNext()) {
            yp8 yp8Var = (yp8) it.next();
            yp8Var.i.execute(new s28(yp8Var, yp8Var.h, hefVar, (byte) 21));
        }
    }

    public final void e() {
        et4 et4Var = this.l;
        long j = this.r;
        int i = this.s;
        yr4 yr4Var = fv5.b;
        this.e.v(i, j, et4Var, gj9.e);
    }

    @Override
    public final void f(int i, int i2) {
        dt4 a = this.l.a();
        a.z = i;
        a.A = i2;
        this.l = new et4(a);
        e();
    }

    @Override
    public final void h(long j, boolean z) {
        if (this.u <= 0) {
            Iterator it = this.h.iterator();
            while (it.hasNext()) {
                yp8 yp8Var = (yp8) it.next();
                yp8Var.i.execute(new xp8(yp8Var.h, (byte) 0));
            }
            if (z) {
                gef gefVar = this.q;
                if (gefVar != null) {
                    gefVar.a(j, -9223372036854775807L, this.l, null);
                    return;
                }
                return;
            }
            this.w = j;
            aq8 aq8Var = (aq8) this.k.n(j);
            if (aq8Var != null) {
                this.r = aq8Var.a;
                this.s = aq8Var.b;
                e();
            }
            wp8 wp8Var = this.f;
            bh3 bh3Var = this.e;
            bh3Var.g(j, wp8Var);
            long j2 = this.x;
            if (j2 != -9223372036854775807L && j >= j2) {
                bh3Var.b();
                this.y = true;
            }
        }
    }

    @Override
    public final void k(float f) {
        dt4 a = this.l.a();
        a.a(f);
        this.l = new et4(a);
        e();
    }
}
