package defpackage;
public final class a6c implements Runnable {
    public final byte a;
    public final l6c b;

    public a6c(l6c l6cVar, byte b) {
        this.a = b;
        this.b = l6cVar;
    }

    @Override
    public final void run() {
        w86 w86Var;
        byte b = this.a;
        l6c l6cVar = this.b;
        switch (b) {
            case 0:
                l6cVar.P = null;
                l6cVar.j();
                return;
            default:
                long j = l6cVar.b;
                if (!l6cVar.d && l6cVar.y > 0.0f && (w86Var = (w86) l6cVar.r.getLayoutManager()) != null && w86Var.M0() >= l6cVar.s.c.size() - 3) {
                    if (l6cVar.i()) {
                        l6cVar.j();
                        return;
                    }
                    q4c q4cVar = ah7.s1(l6cVar.a).j4;
                    long j2 = -j;
                    if (!q4cVar.e(j2)) {
                        q4cVar.o(j2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
