package defpackage;
public final class d4e implements Runnable {
    public final byte a;
    public final n4e b;

    public d4e(n4e n4eVar, byte b) {
        this.a = b;
        this.b = n4eVar;
    }

    @Override
    public final void run() {
        xh6 xh6Var;
        byte b = this.a;
        n4e n4eVar = this.b;
        switch (b) {
            case 0:
                n4eVar.S = null;
                n4eVar.j();
                return;
            default:
                long j = n4eVar.b;
                if (!n4eVar.d && n4eVar.y > 0.0f && (xh6Var = (xh6) n4eVar.r.getLayoutManager()) != null && xh6Var.M0() >= n4eVar.s.c.size() - 3) {
                    if (n4eVar.i()) {
                        n4eVar.j();
                        return;
                    }
                    u2e u2eVar = kq7.w1(n4eVar.a).m4;
                    long j2 = -j;
                    if (!u2eVar.f(j2)) {
                        u2eVar.p(j2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
