package defpackage;
public final class u0f implements yua {
    public int a;
    public boolean b;
    public final v0f c;

    public u0f(v0f v0fVar) {
        this.c = v0fVar;
    }

    @Override
    public final void R(int i, boolean z) {
        if (this.a != i || this.b != z) {
            this.a = i;
            this.b = z;
            if (i > nm.M(20.0f)) {
                v0f v0fVar = this.c;
                if (!v0fVar.b0) {
                    v0fVar.i0.s0 = false;
                    v0fVar.b0 = true;
                }
            }
        }
    }
}
