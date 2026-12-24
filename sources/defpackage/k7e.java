package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class k7e extends gzd {
    public final r7e c;

    public k7e(r7e r7eVar) {
        super((byte) 1);
        this.c = r7eVar;
    }

    @Override
    public final void T(xt xtVar, String str, String str2, boolean z) {
        r7e r7eVar = this.c;
        r7eVar.u = xtVar;
        r7eVar.v = str;
        v1g v1gVar = new v1g(new Status(0, null, null, null), xtVar, str, str2, z);
        synchronized (r7eVar.s) {
            TaskCompletionSource taskCompletionSource = r7eVar.p;
            if (taskCompletionSource != null) {
                taskCompletionSource.setResult(v1gVar);
            }
            r7eVar.p = null;
        }
    }

    @Override
    public final void V(int i) {
        this.c.i(i);
    }

    @Override
    public final void W(int i) {
        r7e r7eVar = this.c;
        r7e.g(r7eVar, i);
        if (r7eVar.E != null) {
            r7e.k(r7eVar).post(new u6e(this, i, (byte) 2));
        }
    }

    @Override
    public final void X(int i) {
        r7e.g(this.c, i);
    }

    @Override
    public final void Y(yxd yxdVar) {
        r7e.k(this.c).post(new mee(this, yxdVar, (byte) 18));
    }

    @Override
    public final void Z(int i) {
        r7e.g(this.c, i);
    }

    @Override
    public final void b0(int i) {
        r7e.k(this.c).post(new u6e(this, i, (byte) 1));
    }

    @Override
    public final void c0(kyd kydVar) {
        r7e.k(this.c).post(new f25(this, kydVar, (byte) 20));
    }

    @Override
    public final void d0(int i) {
        r7e.k(this.c).post(new u6e(this, i, (byte) 0));
    }

    @Override
    public final void e0(long j) {
        r7e.f(this.c, j, 0);
    }

    @Override
    public final void f0(int i, long j) {
        r7e.f(this.c, j, i);
    }

    @Override
    public final void h0(int i) {
        r7e.k(this.c).post(new u6e(this, i, (byte) 3));
    }

    @Override
    public final void i0(String str, String str2) {
        r7e.H.b("Receive (type=text, ns=%s) %s", str, str2);
        r7e.k(this.c).post(new x12(this, str, str2, false, (byte) 5));
    }
}
