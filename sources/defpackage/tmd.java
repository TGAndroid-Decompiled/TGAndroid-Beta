package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class tmd extends ned {
    public final and c;

    public tmd(and andVar) {
        super((byte) 1);
        this.c = andVar;
    }

    @Override
    public final void T(ws wsVar, String str, String str2, boolean z) {
        and andVar = this.c;
        andVar.u = wsVar;
        andVar.v = str;
        ihf ihfVar = new ihf(new Status(0, null, null, null), wsVar, str, str2, z);
        synchronized (andVar.s) {
            TaskCompletionSource taskCompletionSource = andVar.p;
            if (taskCompletionSource != null) {
                taskCompletionSource.setResult(ihfVar);
            }
            andVar.p = null;
        }
    }

    @Override
    public final void V(int i) {
        this.c.i(i);
    }

    @Override
    public final void W(int i) {
        and andVar = this.c;
        and.g(andVar, i);
        if (andVar.E != null) {
            and.k(andVar).post(new dmd(this, i, (byte) 2));
        }
    }

    @Override
    public final void X(int i) {
        and.g(this.c, i);
    }

    @Override
    public final void Y(cdd cddVar) {
        and.k(this.c).post(new zt4(this, cddVar, (byte) 20));
    }

    @Override
    public final void Z(int i) {
        and.g(this.c, i);
    }

    @Override
    public final void b0(int i) {
        and.k(this.c).post(new dmd(this, i, (byte) 1));
    }

    @Override
    public final void c0(odd oddVar) {
        and.k(this.c).post(new ttd(this, oddVar, (byte) 17));
    }

    @Override
    public final void d0(int i) {
        and.k(this.c).post(new dmd(this, i, (byte) 0));
    }

    @Override
    public final void e0(long j) {
        and.f(this.c, j, 0);
    }

    @Override
    public final void f0(int i, long j) {
        and.f(this.c, j, i);
    }

    @Override
    public final void h0(int i) {
        and.k(this.c).post(new dmd(this, i, (byte) 3));
    }

    @Override
    public final void i0(String str, String str2) {
        and.H.b("Receive (type=text, ns=%s) %s", str, str2);
        and.k(this.c).post(new uz1(this, str, str2, false, (byte) 6));
    }
}
