package defpackage;
public final class a4c implements Runnable {
    public final byte a;
    public final l4c b;

    public a4c(l4c l4cVar, byte b) {
        this.a = b;
        this.b = l4cVar;
    }

    @Override
    public final void run() {
        e76 e76Var;
        byte b = this.a;
        l4c l4cVar = this.b;
        switch (b) {
            case 0:
                l4cVar.P = null;
                l4cVar.j();
                return;
            default:
                long j = l4cVar.b;
                if (!l4cVar.d && l4cVar.y > 0.0f && (e76Var = (e76) l4cVar.r.getLayoutManager()) != null && e76Var.M0() >= l4cVar.s.c.size() - 3) {
                    if (l4cVar.i()) {
                        l4cVar.j();
                        return;
                    }
                    p2c p2cVar = ef7.s1(l4cVar.a).h4;
                    long j2 = -j;
                    if (!p2cVar.e(j2)) {
                        p2cVar.o(j2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
