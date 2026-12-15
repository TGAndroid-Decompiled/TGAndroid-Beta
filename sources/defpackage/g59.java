package defpackage;

import android.net.Uri;
import android.os.Looper;
import j$.util.Objects;
public final class g59 extends bi0 {
    public final aa3 i;
    public final u78 j;
    public final mu3 k;
    public final ohf l;
    public final int m;
    public final fs4 n;
    public boolean o = true;
    public long p = -9223372036854775807L;
    public boolean q;
    public boolean r;
    public boolean s;
    public ucc t;
    public hz6 u;

    public g59(hz6 hz6Var, aa3 aa3Var, u78 u78Var, mu3 mu3Var, ohf ohfVar, int i, fs4 fs4Var) {
        this.u = hz6Var;
        this.i = aa3Var;
        this.j = u78Var;
        this.k = mu3Var;
        this.l = ohfVar;
        this.m = i;
        this.n = fs4Var;
    }

    @Override
    public final boolean a(hz6 hz6Var) {
        cz6 cz6Var = i().b;
        cz6Var.getClass();
        cz6 cz6Var2 = hz6Var.b;
        if (cz6Var2 != null && cz6Var2.a.equals(cz6Var.a) && cz6Var2.h == cz6Var.h && Objects.equals(cz6Var2.f, cz6Var.f)) {
            return true;
        }
        return false;
    }

    @Override
    public final zz6 c(w57 w57Var, s37 s37Var, long j) {
        ca3 createDataSource = this.i.createDataSource();
        ucc uccVar = this.t;
        if (uccVar != null) {
            createDataSource.addTransferListener(uccVar);
        }
        cz6 cz6Var = i().b;
        cz6Var.getClass();
        Uri uri = cz6Var.a;
        this.g.getClass();
        return new e59(uri, createDataSource, new s37((cb4) this.j.b, (byte) 11), this.k, new ju3(this.d.c, 0, w57Var), this.l, b(w57Var), this, s37Var, cz6Var.f, this.m, this.n, gmc.T(cz6Var.h), null);
    }

    @Override
    public final synchronized hz6 i() {
        return this.u;
    }

    @Override
    public final void m(ucc uccVar) {
        this.t = uccVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        zo8 zo8Var = this.g;
        zo8Var.getClass();
        mu3 mu3Var = this.k;
        mu3Var.n(myLooper, zo8Var);
        mu3Var.a();
        u();
    }

    @Override
    public final void o(zz6 zz6Var) {
        s1a[] s1aVarArr;
        e59 e59Var = (e59) zz6Var;
        if (e59Var.P) {
            for (s1a s1aVar : e59Var.M) {
                s1aVar.l();
                gu3 gu3Var = s1aVar.h;
                if (gu3Var != null) {
                    gu3Var.c(s1aVar.e);
                    s1aVar.h = null;
                    s1aVar.g = null;
                }
            }
        }
        e59Var.y.d0(e59Var);
        e59Var.I.removeCallbacksAndMessages(null);
        e59Var.J = null;
        e59Var.k0 = true;
    }

    @Override
    public final void q() {
        this.k.release();
    }

    @Override
    public final synchronized void t(hz6 hz6Var) {
        this.u = hz6Var;
    }

    public final void u() {
        bz6 bz6Var;
        long j = this.p;
        boolean z = this.q;
        boolean z2 = this.r;
        hz6 i = i();
        if (z2) {
            bz6Var = i.c;
        } else {
            bz6Var = null;
        }
        a2c uvaVar = new uva(-9223372036854775807L, -9223372036854775807L, j, j, 0L, 0L, z, false, false, null, i, bz6Var);
        if (this.o) {
            uvaVar = new uo6(uvaVar, (byte) 1);
        }
        n(uvaVar);
    }

    public final void v(long j, u7a u7aVar, boolean z) {
        if (!this.s || !u7aVar.e()) {
            this.s = !u7aVar.e();
            if (j == -9223372036854775807L) {
                j = this.p;
            }
            boolean d = u7aVar.d();
            if (!this.o && this.p == j && this.q == d && this.r == z) {
                return;
            }
            this.p = j;
            this.q = d;
            this.r = z;
            this.o = false;
            u();
        }
    }
}
