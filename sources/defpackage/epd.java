package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class epd extends xgd {
    public final lpd c;

    public epd(lpd lpdVar) {
        super((byte) 1);
        this.c = lpdVar;
    }

    @Override
    public final void T(vr vrVar, String str, String str2, boolean z) {
        lpd lpdVar = this.c;
        lpdVar.u = vrVar;
        lpdVar.v = str;
        rjf rjfVar = new rjf(new Status(0, null, null, null), vrVar, str, str2, z);
        synchronized (lpdVar.s) {
            TaskCompletionSource taskCompletionSource = lpdVar.p;
            if (taskCompletionSource != null) {
                taskCompletionSource.setResult(rjfVar);
            }
            lpdVar.p = null;
        }
    }

    @Override
    public final void V(int i) {
        this.c.i(i);
    }

    @Override
    public final void W(int i) {
        lpd lpdVar = this.c;
        lpd.g(lpdVar, i);
        if (lpdVar.E != null) {
            lpd.k(lpdVar).post(new ood(this, i, (byte) 2));
        }
    }

    @Override
    public final void X(int i) {
        lpd.g(this.c, i);
    }

    @Override
    public final void Y(mfd mfdVar) {
        lpd.k(this.c).post(new vu4(this, mfdVar, (byte) 20));
    }

    @Override
    public final void Z(int i) {
        lpd.g(this.c, i);
    }

    @Override
    public final void b0(int i) {
        lpd.k(this.c).post(new ood(this, i, (byte) 1));
    }

    @Override
    public final void c0(yfd yfdVar) {
        lpd.k(this.c).post(new ewd(this, yfdVar, (byte) 17));
    }

    @Override
    public final void d0(int i) {
        lpd.k(this.c).post(new ood(this, i, (byte) 0));
    }

    @Override
    public final void e0(long j) {
        lpd.f(this.c, j, 0);
    }

    @Override
    public final void f0(int i, long j) {
        lpd.f(this.c, j, i);
    }

    @Override
    public final void h0(int i) {
        lpd.k(this.c).post(new ood(this, i, (byte) 3));
    }

    @Override
    public final void i0(String str, String str2) {
        lpd.H.b("Receive (type=text, ns=%s) %s", str, str2);
        lpd.k(this.c).post(new jz1(this, str, str2, false, (byte) 5));
    }
}
