package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class bud extends vld {
    public final iud c;

    public bud(iud iudVar) {
        super((byte) 1);
        this.c = iudVar;
    }

    @Override
    public final void T(vs vsVar, String str, String str2, boolean z) {
        iud iudVar = this.c;
        iudVar.u = vsVar;
        iudVar.v = str;
        oof oofVar = new oof(new Status(0, null, null, null), vsVar, str, str2, z);
        synchronized (iudVar.s) {
            TaskCompletionSource taskCompletionSource = iudVar.p;
            if (taskCompletionSource != null) {
                taskCompletionSource.setResult(oofVar);
            }
            iudVar.p = null;
        }
    }

    @Override
    public final void V(int i) {
        this.c.i(i);
    }

    @Override
    public final void W(int i) {
        iud iudVar = this.c;
        iud.g(iudVar, i);
        if (iudVar.E != null) {
            iud.k(iudVar).post(new ltd(this, i, (byte) 2));
        }
    }

    @Override
    public final void X(int i) {
        iud.g(this.c, i);
    }

    @Override
    public final void Y(kkd kkdVar) {
        iud.k(this.c).post(new tw4(this, kkdVar, (byte) 20));
    }

    @Override
    public final void Z(int i) {
        iud.g(this.c, i);
    }

    @Override
    public final void b0(int i) {
        iud.k(this.c).post(new ltd(this, i, (byte) 1));
    }

    @Override
    public final void c0(wkd wkdVar) {
        iud.k(this.c).post(new b1e(this, wkdVar, (byte) 17));
    }

    @Override
    public final void d0(int i) {
        iud.k(this.c).post(new ltd(this, i, (byte) 0));
    }

    @Override
    public final void e0(long j) {
        iud.f(this.c, j, 0);
    }

    @Override
    public final void f0(int i, long j) {
        iud.f(this.c, j, i);
    }

    @Override
    public final void h0(int i) {
        iud.k(this.c).post(new ltd(this, i, (byte) 3));
    }

    @Override
    public final void i0(String str, String str2) {
        iud.H.b("Receive (type=text, ns=%s) %s", str, str2);
        iud.k(this.c).post(new b02(this, str, str2, false, (byte) 5));
    }
}
