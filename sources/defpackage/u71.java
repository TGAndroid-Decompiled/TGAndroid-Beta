package defpackage;
public final class u71 implements Runnable {
    public final byte a;
    public final w71 b;
    public final v71 c;

    public u71(w71 w71Var, v71 v71Var, byte b) {
        this.a = b;
        this.b = w71Var;
        this.c = v71Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        v71 v71Var = this.c;
        w71 w71Var = this.b;
        switch (b) {
            case 0:
                w71Var.a.post(new u71(w71Var, v71Var, (byte) 1));
                return;
            default:
                w71Var.f0 = false;
                gc2 gc2Var = w71Var.a;
                gc2Var.getMessageObject().N0 = true;
                v71Var.f.clear();
                gc2Var.invalidate();
                return;
        }
    }
}
