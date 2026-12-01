package defpackage;
public final class mac implements rra {
    public int a;
    public boolean b;
    public final nac c;

    public mac(nac nacVar) {
        this.c = nacVar;
    }

    @Override
    public final void L(int i, boolean z) {
        if (this.a != i || this.b != z) {
            this.a = i;
            this.b = z;
            if (i > gl.M(20.0f)) {
                nac nacVar = this.c;
                if (!nacVar.n0) {
                    nacVar.u0.p0 = false;
                    nacVar.n0 = true;
                }
            }
        }
    }
}
