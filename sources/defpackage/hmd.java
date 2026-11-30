package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class hmd extends bed {
    public final omd c;

    public hmd(omd omdVar) {
        super((byte) 1);
        this.c = omdVar;
    }

    @Override
    public final void T(wr wrVar, String str, String str2, boolean z) {
        omd omdVar = this.c;
        omdVar.u = wrVar;
        omdVar.v = str;
        wgf wgfVar = new wgf(new Status(0, null, null, null), wrVar, str, str2, z);
        synchronized (omdVar.s) {
            TaskCompletionSource taskCompletionSource = omdVar.p;
            if (taskCompletionSource != null) {
                taskCompletionSource.setResult(wgfVar);
            }
            omdVar.p = null;
        }
    }

    @Override
    public final void V(int i) {
        this.c.i(i);
    }

    @Override
    public final void W(int i) {
        omd omdVar = this.c;
        omd.g(omdVar, i);
        if (omdVar.E != null) {
            omd.k(omdVar).post(new rld(this, i, (byte) 2));
        }
    }

    @Override
    public final void X(int i) {
        omd.g(this.c, i);
    }

    @Override
    public final void Y(qcd qcdVar) {
        omd.k(this.c).post(new ut4(this, qcdVar, (byte) 20));
    }

    @Override
    public final void Z(int i) {
        omd.g(this.c, i);
    }

    @Override
    public final void b0(int i) {
        omd.k(this.c).post(new rld(this, i, (byte) 1));
    }

    @Override
    public final void c0(cdd cddVar) {
        omd.k(this.c).post(new ftd(this, cddVar, (byte) 17));
    }

    @Override
    public final void d0(int i) {
        omd.k(this.c).post(new rld(this, i, (byte) 0));
    }

    @Override
    public final void e0(long j) {
        omd.f(this.c, j, 0);
    }

    @Override
    public final void f0(int i, long j) {
        omd.f(this.c, j, i);
    }

    @Override
    public final void h0(int i) {
        omd.k(this.c).post(new rld(this, i, (byte) 3));
    }

    @Override
    public final void i0(String str, String str2) {
        omd.H.b("Receive (type=text, ns=%s) %s", str, str2);
        omd.k(this.c).post(new xy1(this, str, str2, false, (byte) 6));
    }
}
