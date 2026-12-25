package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class b6e extends xxd {
    public final i6e c;

    public b6e(i6e i6eVar) {
        super((byte) 1);
        this.c = i6eVar;
    }

    @Override
    public final void T(xt xtVar, String str, String str2, boolean z) {
        i6e i6eVar = this.c;
        i6eVar.u = xtVar;
        i6eVar.v = str;
        m0g m0gVar = new m0g(new Status(0, null, null, null), xtVar, str, str2, z);
        synchronized (i6eVar.s) {
            TaskCompletionSource taskCompletionSource = i6eVar.p;
            if (taskCompletionSource != null) {
                taskCompletionSource.setResult(m0gVar);
            }
            i6eVar.p = null;
        }
    }

    @Override
    public final void V(int i) {
        this.c.i(i);
    }

    @Override
    public final void W(int i) {
        i6e i6eVar = this.c;
        i6e.g(i6eVar, i);
        if (i6eVar.E != null) {
            i6e.k(i6eVar).post(new l5e(this, i, (byte) 2));
        }
    }

    @Override
    public final void X(int i) {
        i6e.g(this.c, i);
    }

    @Override
    public final void Y(pwd pwdVar) {
        i6e.k(this.c).post(new dde(this, pwdVar, (byte) 18));
    }

    @Override
    public final void Z(int i) {
        i6e.g(this.c, i);
    }

    @Override
    public final void b0(int i) {
        i6e.k(this.c).post(new l5e(this, i, (byte) 1));
    }

    @Override
    public final void c0(bxd bxdVar) {
        i6e.k(this.c).post(new d25(this, bxdVar, (byte) 20));
    }

    @Override
    public final void d0(int i) {
        i6e.k(this.c).post(new l5e(this, i, (byte) 0));
    }

    @Override
    public final void e0(long j) {
        i6e.f(this.c, j, 0);
    }

    @Override
    public final void f0(int i, long j) {
        i6e.f(this.c, j, i);
    }

    @Override
    public final void h0(int i) {
        i6e.k(this.c).post(new l5e(this, i, (byte) 3));
    }

    @Override
    public final void i0(String str, String str2) {
        i6e.H.b("Receive (type=text, ns=%s) %s", str, str2);
        i6e.k(this.c).post(new v12(this, str, str2, false, (byte) 5));
    }
}
