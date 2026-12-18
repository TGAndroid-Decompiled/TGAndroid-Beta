package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class v4e extends swd {
    public final c5e c;

    public v4e(c5e c5eVar) {
        super((byte) 1);
        this.c = c5eVar;
    }

    @Override
    public final void T(ws wsVar, String str, String str2, boolean z) {
        c5e c5eVar = this.c;
        c5eVar.u = wsVar;
        c5eVar.v = str;
        izf izfVar = new izf(new Status(0, null, null, null), wsVar, str, str2, z);
        synchronized (c5eVar.s) {
            TaskCompletionSource taskCompletionSource = c5eVar.p;
            if (taskCompletionSource != null) {
                taskCompletionSource.setResult(izfVar);
            }
            c5eVar.p = null;
        }
    }

    @Override
    public final void V(int i) {
        this.c.i(i);
    }

    @Override
    public final void W(int i) {
        c5e c5eVar = this.c;
        c5e.g(c5eVar, i);
        if (c5eVar.E != null) {
            c5e.k(c5eVar).post(new f4e(this, i, (byte) 2));
        }
    }

    @Override
    public final void X(int i) {
        c5e.g(this.c, i);
    }

    @Override
    public final void Y(kvd kvdVar) {
        c5e.k(this.c).post(new vbe(this, kvdVar, (byte) 18));
    }

    @Override
    public final void Z(int i) {
        c5e.g(this.c, i);
    }

    @Override
    public final void b0(int i) {
        c5e.k(this.c).post(new f4e(this, i, (byte) 1));
    }

    @Override
    public final void c0(wvd wvdVar) {
        c5e.k(this.c).post(new a15(this, wvdVar, (byte) 20));
    }

    @Override
    public final void d0(int i) {
        c5e.k(this.c).post(new f4e(this, i, (byte) 0));
    }

    @Override
    public final void e0(long j) {
        c5e.f(this.c, j, 0);
    }

    @Override
    public final void f0(int i, long j) {
        c5e.f(this.c, j, i);
    }

    @Override
    public final void h0(int i) {
        c5e.k(this.c).post(new f4e(this, i, (byte) 3));
    }

    @Override
    public final void i0(String str, String str2) {
        c5e.H.b("Receive (type=text, ns=%s) %s", str, str2);
        c5e.k(this.c).post(new z02(this, str, str2, false, (byte) 5));
    }
}
