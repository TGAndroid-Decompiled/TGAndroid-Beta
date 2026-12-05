package defpackage;
public final class hx5 implements Runnable {
    public final byte a;
    public final m7 b;

    public hx5(m7 m7Var, byte b) {
        this.a = b;
        this.b = m7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        m7 m7Var = this.b;
        switch (b) {
            case 0:
                pl.G3(m7Var);
                return;
            case 1:
                pl.G3(m7Var);
                return;
            case 2:
                pl.G3(m7Var);
                return;
            default:
                pl.G3(m7Var);
                return;
        }
    }
}
