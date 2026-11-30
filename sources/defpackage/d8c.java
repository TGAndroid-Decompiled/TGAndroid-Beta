package defpackage;
public final class d8c implements ipa {
    public int a;
    public boolean b;
    public final e8c c;

    public d8c(e8c e8cVar) {
        this.c = e8cVar;
    }

    @Override
    public final void K(int i, boolean z) {
        if (this.a != i || this.b != z) {
            this.a = i;
            this.b = z;
            if (i > gl.M(20.0f)) {
                e8c e8cVar = this.c;
                if (!e8cVar.h0) {
                    e8cVar.o0.r0 = false;
                    e8cVar.h0 = true;
                }
            }
        }
    }
}
