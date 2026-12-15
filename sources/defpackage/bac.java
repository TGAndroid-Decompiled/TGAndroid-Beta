package defpackage;
public final class bac implements Runnable {
    public final byte a;
    public final lac b;

    public bac(lac lacVar, byte b) {
        this.a = b;
        this.b = lacVar;
    }

    @Override
    public final void run() {
        lb6 lb6Var;
        byte b = this.a;
        lac lacVar = this.b;
        switch (b) {
            case 0:
                lacVar.P = null;
                lacVar.j();
                return;
            default:
                long j = lacVar.b;
                if (!lacVar.d && lacVar.y > 0.0f && (lb6Var = (lb6) lacVar.r.getLayoutManager()) != null && lb6Var.M0() >= lacVar.s.c.size() - 3) {
                    if (lacVar.i()) {
                        lacVar.j();
                        return;
                    }
                    s8c s8cVar = ij7.s1(lacVar.a).j4;
                    long j2 = -j;
                    if (!s8cVar.e(j2)) {
                        s8cVar.o(j2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
