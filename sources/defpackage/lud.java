package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class lud extends emd {
    public final sud c;

    public lud(sud sudVar) {
        super((byte) 1);
        this.c = sudVar;
    }

    @Override
    public final void T(vs vsVar, String str, String str2, boolean z) {
        sud sudVar = this.c;
        sudVar.u = vsVar;
        sudVar.v = str;
        yof yofVar = new yof(new Status(0, null, null, null), vsVar, str, str2, z);
        synchronized (sudVar.s) {
            TaskCompletionSource taskCompletionSource = sudVar.p;
            if (taskCompletionSource != null) {
                taskCompletionSource.setResult(yofVar);
            }
            sudVar.p = null;
        }
    }

    @Override
    public final void V(int i) {
        this.c.i(i);
    }

    @Override
    public final void W(int i) {
        sud sudVar = this.c;
        sud.g(sudVar, i);
        if (sudVar.E != null) {
            sud.k(sudVar).post(new vtd(this, i, (byte) 2));
        }
    }

    @Override
    public final void X(int i) {
        sud.g(this.c, i);
    }

    @Override
    public final void Y(tkd tkdVar) {
        sud.k(this.c).post(new vw4(this, tkdVar, (byte) 20));
    }

    @Override
    public final void Z(int i) {
        sud.g(this.c, i);
    }

    @Override
    public final void b0(int i) {
        sud.k(this.c).post(new vtd(this, i, (byte) 1));
    }

    @Override
    public final void c0(fld fldVar) {
        sud.k(this.c).post(new l1e(this, fldVar, (byte) 17));
    }

    @Override
    public final void d0(int i) {
        sud.k(this.c).post(new vtd(this, i, (byte) 0));
    }

    @Override
    public final void e0(long j) {
        sud.f(this.c, j, 0);
    }

    @Override
    public final void f0(int i, long j) {
        sud.f(this.c, j, i);
    }

    @Override
    public final void h0(int i) {
        sud.k(this.c).post(new vtd(this, i, (byte) 3));
    }

    @Override
    public final void i0(String str, String str2) {
        sud.H.b("Receive (type=text, ns=%s) %s", str, str2);
        sud.k(this.c).post(new b02(this, str, str2, false, (byte) 5));
    }
}
