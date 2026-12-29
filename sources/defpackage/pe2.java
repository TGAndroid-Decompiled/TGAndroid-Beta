package defpackage;
public final class pe2 {
    public u3c a;
    public boolean b;
    public float c;

    public pe2(u3c u3cVar, boolean z) {
        this.a = u3cVar;
        this.b = z;
    }

    public final void a(int i, int i2, oe2 oe2Var) {
        float f = i / i2;
        if (this.c != f) {
            this.c = f;
            if (!og5.t5 && oe2Var.f.size() % 2 == 1) {
                oe2Var.D();
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && pe2.class == obj.getClass()) {
            pe2 pe2Var = (pe2) obj;
            if (this.b == pe2Var.b && dc7.G1(this.a.peer) == dc7.G1(pe2Var.a.peer)) {
                return true;
            }
        }
        return false;
    }
}
