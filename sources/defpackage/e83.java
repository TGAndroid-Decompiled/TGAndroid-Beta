package defpackage;

import java.io.IOException;
public final class e83 implements ke6 {
    public final h83 a;

    public e83(h83 h83Var) {
        this.a = h83Var;
    }

    public final void a() {
        long j;
        h83 h83Var = this.a;
        synchronized (pod.b) {
            if (pod.c) {
                j = pod.d;
            } else {
                j = -9223372036854775807L;
            }
        }
        h83Var.N = j;
        h83Var.z(true);
    }

    @Override
    public final le6 c2(ne6 ne6Var, long j, long j2, IOException iOException, int i) {
        h38 h38Var = (h38) ne6Var;
        h83 h83Var = this.a;
        wp wpVar = h83Var.r;
        he6 he6Var = new he6(h38Var.a, h38Var.b, j);
        t7b t7bVar = h38Var.d;
        he6Var.d = t7bVar.c;
        he6Var.e = t7bVar.d;
        he6Var.f = j2;
        he6Var.g = t7bVar.b;
        wpVar.s(new ie6(he6Var), h38Var.c, iOException, true);
        h83Var.n.getClass();
        h83Var.y(iOException);
        return n17.y;
    }

    @Override
    public final void f0(ne6 ne6Var, long j, long j2) {
        h38 h38Var = (h38) ne6Var;
        h83 h83Var = this.a;
        he6 he6Var = new he6(h38Var.a, h38Var.b, j);
        t7b t7bVar = h38Var.d;
        he6Var.d = t7bVar.c;
        he6Var.e = t7bVar.d;
        he6Var.f = j2;
        he6Var.g = t7bVar.b;
        ie6 ie6Var = new ie6(he6Var);
        h83Var.n.getClass();
        h83Var.r.p(ie6Var, h38Var.c);
        h83Var.N = ((Long) h38Var.f).longValue() - j;
        h83Var.z(true);
    }

    @Override
    public final void w(ne6 ne6Var, long j, long j2, boolean z) {
        this.a.x((h38) ne6Var, j, j2);
    }

    @Override
    public final void R0(ne6 ne6Var, long j, long j2, int i) {
    }
}
