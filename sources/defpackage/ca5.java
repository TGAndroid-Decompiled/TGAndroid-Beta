package defpackage;
public final class ca5 implements Runnable {
    public final byte a;
    public final l85 b;
    public final String c;

    public ca5(l85 l85Var, String str, byte b) {
        this.a = b;
        this.b = l85Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        l85 l85Var = this.b;
        switch (b) {
            case 0:
                l85Var.a(str);
                return;
            default:
                l85Var.a(str);
                return;
        }
    }
}
