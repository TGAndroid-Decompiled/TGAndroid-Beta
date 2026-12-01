package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class apd extends tgd {
    public final hpd c;

    public apd(hpd hpdVar) {
        super((byte) 1);
        this.c = hpdVar;
    }

    @Override
    public final void T(vr vrVar, String str, String str2, boolean z) {
        hpd hpdVar = this.c;
        hpdVar.u = vrVar;
        hpdVar.v = str;
        njf njfVar = new njf(new Status(0, null, null, null), vrVar, str, str2, z);
        synchronized (hpdVar.s) {
            TaskCompletionSource taskCompletionSource = hpdVar.p;
            if (taskCompletionSource != null) {
                taskCompletionSource.setResult(njfVar);
            }
            hpdVar.p = null;
        }
    }

    @Override
    public final void V(int i) {
        this.c.i(i);
    }

    @Override
    public final void W(int i) {
        hpd hpdVar = this.c;
        hpd.g(hpdVar, i);
        if (hpdVar.E != null) {
            hpd.k(hpdVar).post(new kod(this, i, (byte) 2));
        }
    }

    @Override
    public final void X(int i) {
        hpd.g(this.c, i);
    }

    @Override
    public final void Y(ifd ifdVar) {
        hpd.k(this.c).post(new vu4(this, ifdVar, (byte) 20));
    }

    @Override
    public final void Z(int i) {
        hpd.g(this.c, i);
    }

    @Override
    public final void b0(int i) {
        hpd.k(this.c).post(new kod(this, i, (byte) 1));
    }

    @Override
    public final void c0(ufd ufdVar) {
        hpd.k(this.c).post(new awd(this, ufdVar, (byte) 17));
    }

    @Override
    public final void d0(int i) {
        hpd.k(this.c).post(new kod(this, i, (byte) 0));
    }

    @Override
    public final void e0(long j) {
        hpd.f(this.c, j, 0);
    }

    @Override
    public final void f0(int i, long j) {
        hpd.f(this.c, j, i);
    }

    @Override
    public final void h0(int i) {
        hpd.k(this.c).post(new kod(this, i, (byte) 3));
    }

    @Override
    public final void i0(String str, String str2) {
        hpd.H.b("Receive (type=text, ns=%s) %s", str, str2);
        hpd.k(this.c).post(new jz1(this, str, str2, false, (byte) 5));
    }
}
