package defpackage;
public final class iac implements Runnable {
    public final byte a;
    public final sac b;

    public iac(sac sacVar, byte b) {
        this.a = b;
        this.b = sacVar;
    }

    @Override
    public final void run() {
        nb6 nb6Var;
        byte b = this.a;
        sac sacVar = this.b;
        switch (b) {
            case 0:
                sacVar.P = null;
                sacVar.j();
                return;
            default:
                long j = sacVar.b;
                if (!sacVar.d && sacVar.y > 0.0f && (nb6Var = (nb6) sacVar.r.getLayoutManager()) != null && nb6Var.M0() >= sacVar.s.c.size() - 3) {
                    if (sacVar.i()) {
                        sacVar.j();
                        return;
                    }
                    z8c z8cVar = lj7.s1(sacVar.a).j4;
                    long j2 = -j;
                    if (!z8cVar.e(j2)) {
                        z8cVar.o(j2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
