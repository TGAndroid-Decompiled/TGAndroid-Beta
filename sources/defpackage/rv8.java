package defpackage;
public final class rv8 implements Runnable {
    public final byte a;
    public final wv8 b;

    public rv8(wv8 wv8Var, byte b) {
        this.a = b;
        this.b = wv8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wv8 wv8Var = this.b;
        switch (b) {
            case 0:
                om2 om2Var = wv8Var.h;
                if (om2Var != null) {
                    om2Var.close();
                    return;
                }
                return;
            default:
                wv8Var.a();
                return;
        }
    }
}
