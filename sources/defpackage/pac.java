package defpackage;
public final class pac implements ura {
    public int a;
    public boolean b;
    public final qac c;

    public pac(qac qacVar) {
        this.c = qacVar;
    }

    @Override
    public final void L(int i, boolean z) {
        if (this.a != i || this.b != z) {
            this.a = i;
            this.b = z;
            if (i > gl.M(20.0f)) {
                qac qacVar = this.c;
                if (!qacVar.n0) {
                    qacVar.u0.p0 = false;
                    qacVar.n0 = true;
                }
            }
        }
    }
}
