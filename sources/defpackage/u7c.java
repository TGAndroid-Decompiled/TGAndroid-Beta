package defpackage;
public final class u7c implements Runnable {
    public final byte a;
    public final f8c b;

    public u7c(f8c f8cVar, byte b) {
        this.a = b;
        this.b = f8cVar;
    }

    @Override
    public final void run() {
        l96 l96Var;
        byte b = this.a;
        f8c f8cVar = this.b;
        switch (b) {
            case 0:
                f8cVar.P = null;
                f8cVar.j();
                return;
            default:
                long j = f8cVar.b;
                if (!f8cVar.d && f8cVar.y > 0.0f && (l96Var = (l96) f8cVar.r.getLayoutManager()) != null && l96Var.M0() >= f8cVar.s.c.size() - 3) {
                    if (f8cVar.i()) {
                        f8cVar.j();
                        return;
                    }
                    l6c l6cVar = qh7.s1(f8cVar.a).j4;
                    long j2 = -j;
                    if (!l6cVar.e(j2)) {
                        l6cVar.o(j2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
