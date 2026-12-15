package defpackage;
public final class da5 implements Runnable {
    public final byte a;
    public final m85 b;
    public final String c;

    public da5(m85 m85Var, String str, byte b) {
        this.a = b;
        this.b = m85Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        m85 m85Var = this.b;
        switch (b) {
            case 0:
                m85Var.a(str);
                return;
            default:
                m85Var.a(str);
                return;
        }
    }
}
