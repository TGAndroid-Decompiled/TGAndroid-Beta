package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class eqd extends whd {
    public final lqd c;

    public eqd(lqd lqdVar) {
        super((byte) 1);
        this.c = lqdVar;
    }

    @Override
    public final void T(is isVar, String str, String str2, boolean z) {
        lqd lqdVar = this.c;
        lqdVar.u = isVar;
        lqdVar.v = str;
        rkf rkfVar = new rkf(new Status(0, null, null, null), isVar, str, str2, z);
        synchronized (lqdVar.s) {
            TaskCompletionSource taskCompletionSource = lqdVar.p;
            if (taskCompletionSource != null) {
                taskCompletionSource.setResult(rkfVar);
            }
            lqdVar.p = null;
        }
    }

    @Override
    public final void V(int i) {
        this.c.i(i);
    }

    @Override
    public final void W(int i) {
        lqd lqdVar = this.c;
        lqd.g(lqdVar, i);
        if (lqdVar.E != null) {
            lqd.k(lqdVar).post(new opd(this, i, (byte) 2));
        }
    }

    @Override
    public final void X(int i) {
        lqd.g(this.c, i);
    }

    @Override
    public final void Y(lgd lgdVar) {
        lqd.k(this.c).post(new pv4(this, lgdVar, (byte) 20));
    }

    @Override
    public final void Z(int i) {
        lqd.g(this.c, i);
    }

    @Override
    public final void b0(int i) {
        lqd.k(this.c).post(new opd(this, i, (byte) 1));
    }

    @Override
    public final void c0(xgd xgdVar) {
        lqd.k(this.c).post(new dxd(this, xgdVar, (byte) 17));
    }

    @Override
    public final void d0(int i) {
        lqd.k(this.c).post(new opd(this, i, (byte) 0));
    }

    @Override
    public final void e0(long j) {
        lqd.f(this.c, j, 0);
    }

    @Override
    public final void f0(int i, long j) {
        lqd.f(this.c, j, i);
    }

    @Override
    public final void h0(int i) {
        lqd.k(this.c).post(new opd(this, i, (byte) 3));
    }

    @Override
    public final void i0(String str, String str2) {
        lqd.H.b("Receive (type=text, ns=%s) %s", str, str2);
        lqd.k(this.c).post(new wz1(this, str, str2, false, (byte) 5));
    }
}
