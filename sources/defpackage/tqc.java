package defpackage;
public final class tqc implements h6b {
    public int a;
    public boolean b;
    public final uqc c;

    public tqc(uqc uqcVar) {
        this.c = uqcVar;
    }

    @Override
    public final void Q(int i, boolean z) {
        if (this.a != i || this.b != z) {
            this.a = i;
            this.b = z;
            if (i > cn.M(20.0f)) {
                uqc uqcVar = this.c;
                if (!uqcVar.b0) {
                    uqcVar.i0.s0 = false;
                    uqcVar.b0 = true;
                }
            }
        }
    }
}
