package defpackage;
public final class ud7 implements Runnable {
    public final byte a;
    public final su2 b;
    public final int c;

    public ud7(su2 su2Var, int i, byte b) {
        this.a = b;
        this.b = su2Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        su2 su2Var = this.b;
        switch (b) {
            case 0:
                su2Var.accept(Integer.valueOf(i));
                return;
            default:
                su2Var.accept(Integer.valueOf(i));
                return;
        }
    }
}
