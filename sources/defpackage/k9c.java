package defpackage;
public final class k9c implements qqa {
    public int a;
    public boolean b;
    public final l9c c;

    public k9c(l9c l9cVar) {
        this.c = l9cVar;
    }

    @Override
    public final void K(int i, boolean z) {
        if (this.a != i || this.b != z) {
            this.a = i;
            this.b = z;
            if (i > hl.M(20.0f)) {
                l9c l9cVar = this.c;
                if (!l9cVar.n0) {
                    l9cVar.u0.r0 = false;
                    l9cVar.n0 = true;
                }
            }
        }
    }
}
