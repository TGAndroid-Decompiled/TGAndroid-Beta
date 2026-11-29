package defpackage;
public final class j86 implements Runnable {
    public final byte a;
    public final k86 b;
    public final o86 c;

    public j86(k86 k86Var, o86 o86Var, byte b) {
        this.a = b;
        this.b = k86Var;
        this.c = o86Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o86 o86Var = this.c;
        k86 k86Var = this.b;
        switch (b) {
            case 0:
                k86Var.l(o86Var, false);
                return;
            default:
                k86Var.l(o86Var, false);
                return;
        }
    }
}
