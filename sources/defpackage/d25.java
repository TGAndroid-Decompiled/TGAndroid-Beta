package defpackage;
public final class d25 implements Runnable {
    public final byte a;
    public final n25 b;

    public d25(n25 n25Var, byte b) {
        this.a = b;
        this.b = n25Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n25 n25Var = this.b;
        switch (b) {
            case 0:
                n25Var.n.setVisibility(8);
                return;
            case 1:
                if (!n25Var.B) {
                    n25Var.o.setVisibility(8);
                    return;
                }
                return;
            case 2:
                n25Var.b.presentFragment(new l9b());
                return;
            case 3:
                n25Var.b.presentFragment(new wfe());
                return;
            case 4:
                if (!n25Var.A) {
                    n25Var.i.setVisibility(8);
                }
                ((hn9) n25Var.f.b).C0();
                return;
            default:
                n25Var.f();
                return;
        }
    }
}
