package defpackage;
public final class c5c implements Runnable {
    public final byte a;
    public final n5c b;

    public c5c(n5c n5cVar, byte b) {
        this.a = b;
        this.b = n5cVar;
    }

    @Override
    public final void run() {
        a86 a86Var;
        byte b = this.a;
        n5c n5cVar = this.b;
        switch (b) {
            case 0:
                n5cVar.P = null;
                n5cVar.j();
                return;
            default:
                long j = n5cVar.b;
                if (!n5cVar.d && n5cVar.y > 0.0f && (a86Var = (a86) n5cVar.r.getLayoutManager()) != null && a86Var.M0() >= n5cVar.s.c.size() - 3) {
                    if (n5cVar.i()) {
                        n5cVar.j();
                        return;
                    }
                    s3c s3cVar = fg7.s1(n5cVar.a).h4;
                    long j2 = -j;
                    if (!s3cVar.e(j2)) {
                        s3cVar.o(j2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
