package defpackage;
public final class hye implements Runnable {
    public final byte a;
    public final rye b;

    public hye(rye ryeVar, byte b) {
        this.a = b;
        this.b = ryeVar;
    }

    @Override
    public final void run() {
        xb6 xb6Var;
        byte b = this.a;
        rye ryeVar = this.b;
        switch (b) {
            case 0:
                ryeVar.S = null;
                ryeVar.j();
                return;
            default:
                long j = ryeVar.b;
                if (!ryeVar.d && ryeVar.y > 0.0f && (xb6Var = (xb6) ryeVar.r.getLayoutManager()) != null && xb6Var.M0() >= ryeVar.s.c.size() - 3) {
                    if (ryeVar.i()) {
                        ryeVar.j();
                        return;
                    }
                    wwe wweVar = mk7.w1(ryeVar.a).m4;
                    long j2 = -j;
                    if (!wweVar.f(j2)) {
                        wweVar.p(j2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
