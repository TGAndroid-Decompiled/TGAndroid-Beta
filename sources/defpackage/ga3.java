package defpackage;

import java.io.IOException;
public final class ga3 implements km6 {
    public final ja3 a;

    public ga3(ja3 ja3Var) {
        this.a = ja3Var;
    }

    @Override
    public final lm6 V(nm6 nm6Var, long j, long j2, IOException iOException, int i) {
        od8 od8Var = (od8) nm6Var;
        ja3 ja3Var = this.a;
        lq lqVar = ja3Var.r;
        hm6 hm6Var = new hm6(od8Var.a, od8Var.b, j);
        sjb sjbVar = od8Var.d;
        hm6Var.d = sjbVar.c;
        hm6Var.e = sjbVar.d;
        hm6Var.f = j2;
        hm6Var.g = sjbVar.b;
        lqVar.t(new im6(hm6Var), od8Var.c, iOException, true);
        ja3Var.n.getClass();
        ja3Var.y(iOException);
        return p97.y;
    }

    public final void a() {
        long j;
        ja3 ja3Var = this.a;
        synchronized (i3e.b) {
            if (i3e.c) {
                j = i3e.d;
            } else {
                j = -9223372036854775807L;
            }
        }
        ja3Var.N = j;
        ja3Var.z(true);
    }

    @Override
    public final void o(nm6 nm6Var, long j, long j2, boolean z) {
        this.a.x((od8) nm6Var, j, j2);
    }

    @Override
    public final void x(nm6 nm6Var, long j, long j2) {
        od8 od8Var = (od8) nm6Var;
        ja3 ja3Var = this.a;
        hm6 hm6Var = new hm6(od8Var.a, od8Var.b, j);
        sjb sjbVar = od8Var.d;
        hm6Var.d = sjbVar.c;
        hm6Var.e = sjbVar.d;
        hm6Var.f = j2;
        hm6Var.g = sjbVar.b;
        im6 im6Var = new im6(hm6Var);
        ja3Var.n.getClass();
        ja3Var.r.q(im6Var, od8Var.c);
        ja3Var.N = ((Long) od8Var.f).longValue() - j;
        ja3Var.z(true);
    }

    @Override
    public final void G(nm6 nm6Var, long j, long j2, int i) {
    }
}
