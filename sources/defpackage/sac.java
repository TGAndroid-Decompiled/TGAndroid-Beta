package defpackage;
public final class sac implements vra {
    public int a;
    public boolean b;
    public final tac c;

    public sac(tac tacVar) {
        this.c = tacVar;
    }

    @Override
    public final void M(int i, boolean z) {
        if (this.a != i || this.b != z) {
            this.a = i;
            this.b = z;
            if (i > gl.M(20.0f)) {
                tac tacVar = this.c;
                if (!tacVar.n0) {
                    tacVar.u0.p0 = false;
                    tacVar.n0 = true;
                }
            }
        }
    }
}
