package defpackage;
public final class t2c implements Runnable {
    public final byte a;
    public final e3c b;

    public t2c(e3c e3cVar, byte b) {
        this.a = b;
        this.b = e3cVar;
    }

    @Override
    public final void run() {
        a66 a66Var;
        byte b = this.a;
        e3c e3cVar = this.b;
        switch (b) {
            case 0:
                e3cVar.P = null;
                e3cVar.j();
                return;
            default:
                long j = e3cVar.b;
                if (!e3cVar.d && e3cVar.y > 0.0f && (a66Var = (a66) e3cVar.r.getLayoutManager()) != null && a66Var.M0() >= e3cVar.s.c.size() - 3) {
                    if (e3cVar.i()) {
                        e3cVar.j();
                        return;
                    }
                    h1c h1cVar = ce7.s1(e3cVar.a).h4;
                    long j2 = -j;
                    if (!h1cVar.e(j2)) {
                        h1cVar.o(j2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
