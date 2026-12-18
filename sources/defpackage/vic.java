package defpackage;
public final class vic implements Runnable {
    public final byte a;
    public final fjc b;

    public vic(fjc fjcVar, byte b) {
        this.a = b;
        this.b = fjcVar;
    }

    @Override
    public final void run() {
        ug6 ug6Var;
        byte b = this.a;
        fjc fjcVar = this.b;
        switch (b) {
            case 0:
                fjcVar.S = null;
                fjcVar.j();
                return;
            default:
                long j = fjcVar.b;
                if (!fjcVar.d && fjcVar.y > 0.0f && (ug6Var = (ug6) fjcVar.r.getLayoutManager()) != null && ug6Var.M0() >= fjcVar.s.c.size() - 3) {
                    if (fjcVar.i()) {
                        fjcVar.j();
                        return;
                    }
                    khc khcVar = ep7.s1(fjcVar.a).m4;
                    long j2 = -j;
                    if (!khcVar.e(j2)) {
                        khcVar.o(j2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
