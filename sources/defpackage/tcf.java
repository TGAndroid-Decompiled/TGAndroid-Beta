package defpackage;
public final class tcf implements bqa {
    public int a;
    public boolean b;
    public final ucf c;

    public tcf(ucf ucfVar) {
        this.c = ucfVar;
    }

    @Override
    public final void P(int i, boolean z) {
        if (this.a != i || this.b != z) {
            this.a = i;
            this.b = z;
            if (i > pm.M(20.0f)) {
                ucf ucfVar = this.c;
                if (!ucfVar.b0) {
                    ucfVar.i0.s0 = false;
                    ucfVar.b0 = true;
                }
            }
        }
    }
}
