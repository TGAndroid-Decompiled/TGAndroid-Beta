package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class dqd extends vhd {
    public final kqd c;

    public dqd(kqd kqdVar) {
        super((byte) 1);
        this.c = kqdVar;
    }

    @Override
    public final void T(js jsVar, String str, String str2, boolean z) {
        kqd kqdVar = this.c;
        kqdVar.u = jsVar;
        kqdVar.v = str;
        qkf qkfVar = new qkf(new Status(0, null, null, null), jsVar, str, str2, z);
        synchronized (kqdVar.s) {
            TaskCompletionSource taskCompletionSource = kqdVar.p;
            if (taskCompletionSource != null) {
                taskCompletionSource.setResult(qkfVar);
            }
            kqdVar.p = null;
        }
    }

    @Override
    public final void V(int i) {
        this.c.i(i);
    }

    @Override
    public final void W(int i) {
        kqd kqdVar = this.c;
        kqd.g(kqdVar, i);
        if (kqdVar.E != null) {
            kqd.k(kqdVar).post(new npd(this, i, (byte) 2));
        }
    }

    @Override
    public final void X(int i) {
        kqd.g(this.c, i);
    }

    @Override
    public final void Y(kgd kgdVar) {
        kqd.k(this.c).post(new qv4(this, kgdVar, (byte) 20));
    }

    @Override
    public final void Z(int i) {
        kqd.g(this.c, i);
    }

    @Override
    public final void b0(int i) {
        kqd.k(this.c).post(new npd(this, i, (byte) 1));
    }

    @Override
    public final void c0(wgd wgdVar) {
        kqd.k(this.c).post(new cxd(this, wgdVar, (byte) 17));
    }

    @Override
    public final void d0(int i) {
        kqd.k(this.c).post(new npd(this, i, (byte) 0));
    }

    @Override
    public final void e0(long j) {
        kqd.f(this.c, j, 0);
    }

    @Override
    public final void f0(int i, long j) {
        kqd.f(this.c, j, i);
    }

    @Override
    public final void h0(int i) {
        kqd.k(this.c).post(new npd(this, i, (byte) 3));
    }

    @Override
    public final void i0(String str, String str2) {
        kqd.H.b("Receive (type=text, ns=%s) %s", str, str2);
        kqd.k(this.c).post(new xz1(this, str, str2, false, (byte) 5));
    }
}
