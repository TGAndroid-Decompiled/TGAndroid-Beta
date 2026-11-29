package defpackage;
public final class n8c implements qpa {
    public int a;
    public boolean b;
    public final o8c c;

    public n8c(o8c o8cVar) {
        this.c = o8cVar;
    }

    @Override
    public final void L(int i, boolean z) {
        if (this.a != i || this.b != z) {
            this.a = i;
            this.b = z;
            if (i > hm.L(20.0f)) {
                o8c o8cVar = this.c;
                if (!o8cVar.n0) {
                    o8cVar.u0.r0 = false;
                    o8cVar.n0 = true;
                }
            }
        }
    }
}
