package defpackage;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
public final class isg extends dkg {
    public final psg c;

    public isg(psg psgVar) {
        super((byte) 1);
        this.c = psgVar;
    }

    @Override
    public final void T(kt ktVar, String str, String str2, boolean z) {
        psg psgVar = this.c;
        psgVar.u = ktVar;
        psgVar.v = str;
        omi omiVar = new omi(new Status(0, null, null, null), ktVar, str, str2, z);
        synchronized (psgVar.s) {
            TaskCompletionSource taskCompletionSource = psgVar.p;
            if (taskCompletionSource != null) {
                taskCompletionSource.setResult(omiVar);
            }
            psgVar.p = null;
        }
    }

    @Override
    public final void V(int i) {
        this.c.i(i);
    }

    @Override
    public final void W(int i) {
        psg psgVar = this.c;
        psg.g(psgVar, i);
        if (psgVar.E != null) {
            psg.k(psgVar).post(new srg(this, i, (byte) 2));
        }
    }

    @Override
    public final void X(int i) {
        psg.g(this.c, i);
    }

    @Override
    public final void Y(vig vigVar) {
        psg.k(this.c).post(new hzg(this, vigVar, (byte) 18));
    }

    @Override
    public final void Z(int i) {
        psg.g(this.c, i);
    }

    @Override
    public final void b0(int i) {
        psg.k(this.c).post(new srg(this, i, (byte) 1));
    }

    @Override
    public final void c0(hjg hjgVar) {
        psg.k(this.c).post(new kv4(this, hjgVar, (byte) 20));
    }

    @Override
    public final void d0(int i) {
        psg.k(this.c).post(new srg(this, i, (byte) 0));
    }

    @Override
    public final void e0(long j) {
        psg.f(this.c, j, 0);
    }

    @Override
    public final void f0(int i, long j) {
        psg.f(this.c, j, i);
    }

    @Override
    public final void h0(int i) {
        psg.k(this.c).post(new srg(this, i, (byte) 3));
    }

    @Override
    public final void i0(String str, String str2) {
        psg.H.b("Receive (type=text, ns=%s) %s", str, str2);
        psg.k(this.c).post(new ty1(this, str, str2, false, (byte) 5));
    }
}
