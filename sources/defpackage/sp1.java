package defpackage;
public final class sp1 implements Runnable {
    public final byte a = 1;
    public final byte b;
    public final wu1 c;
    public final boolean d;

    public sp1(int i, wu1 wu1Var, boolean z) {
        this.b = i;
        this.c = wu1Var;
        this.d = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        wu1 wu1Var = this.c;
        byte b2 = this.b;
        switch (b) {
            case 0:
                wu1Var.Bd(b2, z);
                return;
            default:
                if (b2 != 2) {
                    wu1Var.ua();
                    wu1Var.Vc();
                }
                qoh.f(j41.b0(wu1Var), b2, z);
                return;
        }
    }

    public sp1(wu1 wu1Var, boolean z, int i) {
        this.c = wu1Var;
        this.d = z;
        this.b = i;
    }
}
