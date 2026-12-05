package defpackage;
public final class af7 implements Runnable {
    public final byte a;
    public final lv2 b;
    public final int c;

    public af7(lv2 lv2Var, int i, byte b) {
        this.a = b;
        this.b = lv2Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        lv2 lv2Var = this.b;
        switch (b) {
            case 0:
                lv2Var.accept(Integer.valueOf(i));
                return;
            default:
                lv2Var.accept(Integer.valueOf(i));
                return;
        }
    }
}
