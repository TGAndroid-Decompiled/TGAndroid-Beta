package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class skg extends ocg {
    public final alg c;

    public skg(alg algVar) {
        super((byte) 1);
        this.c = algVar;
    }

    @Override
    public final void T(ht htVar, String str, String str2, boolean z) {
        alg algVar = this.c;
        algVar.u = htVar;
        algVar.v = str;
        cfi cfiVar = new cfi(new Status(0, null, null, null), htVar, str, str2, z);
        synchronized (algVar.s) {
            TaskCompletionSource taskCompletionSource = algVar.p;
            if (taskCompletionSource != null) {
                taskCompletionSource.setResult(cfiVar);
            }
            algVar.p = null;
        }
    }

    @Override
    public final void V(int i) {
        this.c.i(i);
    }

    @Override
    public final void W(int i) {
        alg algVar = this.c;
        alg.g(algVar, i);
        if (algVar.E != null) {
            alg.k(algVar).post(new ckg(this, i, (byte) 2));
        }
    }

    @Override
    public final void X(int i) {
        alg.g(this.c, i);
    }

    @Override
    public final void Y(fbg fbgVar) {
        alg.k(this.c).post(new trg(this, fbgVar, (byte) 18));
    }

    @Override
    public final void Z(int i) {
        alg.g(this.c, i);
    }

    @Override
    public final void b0(int i) {
        alg.k(this.c).post(new ckg(this, i, (byte) 1));
    }

    @Override
    public final void c0(rbg rbgVar) {
        alg.k(this.c).post(new ay4(this, rbgVar, (byte) 20));
    }

    @Override
    public final void d0(int i) {
        alg.k(this.c).post(new ckg(this, i, (byte) 0));
    }

    @Override
    public final void e0(long j) {
        alg.f(this.c, j, 0);
    }

    @Override
    public final void f0(int i, long j) {
        alg.f(this.c, j, i);
    }

    @Override
    public final void h0(int i) {
        alg.k(this.c).post(new ckg(this, i, (byte) 3));
    }

    @Override
    public final void i0(String str, String str2) {
        alg.H.b("Receive (type=text, ns=%s) %s", str, str2);
        alg.k(this.c).post(new wz1(this, str, str2, false, (byte) 5));
    }
}
