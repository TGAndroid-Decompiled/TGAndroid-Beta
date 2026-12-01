package defpackage;
public final class f5c implements Runnable {
    public final byte a;
    public final q5c b;

    public f5c(q5c q5cVar, byte b) {
        this.a = b;
        this.b = q5cVar;
    }

    @Override
    public final void run() {
        b86 b86Var;
        byte b = this.a;
        q5c q5cVar = this.b;
        switch (b) {
            case 0:
                q5cVar.P = null;
                q5cVar.j();
                return;
            default:
                long j = q5cVar.b;
                if (!q5cVar.d && q5cVar.y > 0.0f && (b86Var = (b86) q5cVar.r.getLayoutManager()) != null && b86Var.M0() >= q5cVar.s.c.size() - 3) {
                    if (q5cVar.i()) {
                        q5cVar.j();
                        return;
                    }
                    v3c v3cVar = fg7.s1(q5cVar.a).h4;
                    long j2 = -j;
                    if (!v3cVar.e(j2)) {
                        v3cVar.o(j2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
