package defpackage;
public final class h8c implements Runnable {
    public final byte a;
    public final s8c b;

    public h8c(s8c s8cVar, byte b) {
        this.a = b;
        this.b = s8cVar;
    }

    @Override
    public final void run() {
        pa6 pa6Var;
        byte b = this.a;
        s8c s8cVar = this.b;
        switch (b) {
            case 0:
                s8cVar.P = null;
                s8cVar.j();
                return;
            default:
                long j = s8cVar.b;
                if (!s8cVar.d && s8cVar.y > 0.0f && (pa6Var = (pa6) s8cVar.r.getLayoutManager()) != null && pa6Var.M0() >= s8cVar.s.c.size() - 3) {
                    if (s8cVar.i()) {
                        s8cVar.j();
                        return;
                    }
                    z6c z6cVar = li7.s1(s8cVar.a).j4;
                    long j2 = -j;
                    if (!z6cVar.e(j2)) {
                        z6cVar.o(j2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
