package defpackage;
public final class o7c implements Runnable {
    public final byte a;
    public final z7c b;

    public o7c(z7c z7cVar, byte b) {
        this.a = b;
        this.b = z7cVar;
    }

    @Override
    public final void run() {
        g96 g96Var;
        byte b = this.a;
        z7c z7cVar = this.b;
        switch (b) {
            case 0:
                z7cVar.P = null;
                z7cVar.j();
                return;
            default:
                long j = z7cVar.b;
                if (!z7cVar.d && z7cVar.y > 0.0f && (g96Var = (g96) z7cVar.r.getLayoutManager()) != null && g96Var.M0() >= z7cVar.s.c.size() - 3) {
                    if (z7cVar.i()) {
                        z7cVar.j();
                        return;
                    }
                    e6c e6cVar = kh7.s1(z7cVar.a).j4;
                    long j2 = -j;
                    if (!e6cVar.e(j2)) {
                        e6cVar.o(j2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
