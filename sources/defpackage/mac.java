package defpackage;
public final class mac implements Runnable {
    public final byte a;
    public final wac b;

    public mac(wac wacVar, byte b) {
        this.a = b;
        this.b = wacVar;
    }

    @Override
    public final void run() {
        qb6 qb6Var;
        byte b = this.a;
        wac wacVar = this.b;
        switch (b) {
            case 0:
                wacVar.P = null;
                wacVar.j();
                return;
            default:
                long j = wacVar.b;
                if (!wacVar.d && wacVar.y > 0.0f && (qb6Var = (qb6) wacVar.r.getLayoutManager()) != null && qb6Var.M0() >= wacVar.s.c.size() - 3) {
                    if (wacVar.i()) {
                        wacVar.j();
                        return;
                    }
                    d9c d9cVar = oj7.s1(wacVar.a).j4;
                    long j2 = -j;
                    if (!d9cVar.e(j2)) {
                        d9cVar.o(j2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
