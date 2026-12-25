package defpackage;
public final class kpc implements i5b {
    public int a;
    public boolean b;
    public final lpc c;

    public kpc(lpc lpcVar) {
        this.c = lpcVar;
    }

    @Override
    public final void Q(int i, boolean z) {
        if (this.a != i || this.b != z) {
            this.a = i;
            this.b = z;
            if (i > cn.M(20.0f)) {
                lpc lpcVar = this.c;
                if (!lpcVar.b0) {
                    lpcVar.i0.s0 = false;
                    lpcVar.b0 = true;
                }
            }
        }
    }
}
