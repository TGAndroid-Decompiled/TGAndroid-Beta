package defpackage;
public final class h5c implements Runnable {
    public final byte a;
    public final s5c b;

    public h5c(s5c s5cVar, byte b) {
        this.a = b;
        this.b = s5cVar;
    }

    @Override
    public final void run() {
        a86 a86Var;
        byte b = this.a;
        s5c s5cVar = this.b;
        switch (b) {
            case 0:
                s5cVar.P = null;
                s5cVar.j();
                return;
            default:
                long j = s5cVar.b;
                if (!s5cVar.d && s5cVar.y > 0.0f && (a86Var = (a86) s5cVar.r.getLayoutManager()) != null && a86Var.M0() >= s5cVar.s.c.size() - 3) {
                    if (s5cVar.i()) {
                        s5cVar.j();
                        return;
                    }
                    x3c x3cVar = fg7.s1(s5cVar.a).h4;
                    long j2 = -j;
                    if (!x3cVar.e(j2)) {
                        x3cVar.o(j2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
