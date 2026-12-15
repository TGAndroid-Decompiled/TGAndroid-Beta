package defpackage;
public final class aa5 implements Runnable {
    public final byte a;
    public final j85 b;
    public final String c;

    public aa5(j85 j85Var, String str, byte b) {
        this.a = b;
        this.b = j85Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        j85 j85Var = this.b;
        switch (b) {
            case 0:
                j85Var.a(str);
                return;
            default:
                j85Var.a(str);
                return;
        }
    }
}
