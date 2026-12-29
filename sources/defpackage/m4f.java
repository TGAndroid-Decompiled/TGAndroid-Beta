package defpackage;
public final class m4f implements twa {
    public int a;
    public boolean b;
    public final n4f c;

    public m4f(n4f n4fVar) {
        this.c = n4fVar;
    }

    @Override
    public final void R(int i, boolean z) {
        if (this.a != i || this.b != z) {
            this.a = i;
            this.b = z;
            if (i > nm.M(20.0f)) {
                n4f n4fVar = this.c;
                if (!n4fVar.b0) {
                    n4fVar.i0.s0 = false;
                    n4fVar.b0 = true;
                }
            }
        }
    }
}
