package defpackage;
public final class oj4 implements Runnable {
    public final byte a;
    public final wj4 b;
    public final int c;

    public oj4(wj4 wj4Var, int i, byte b) {
        this.a = b;
        this.b = wj4Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        wj4 wj4Var = this.b;
        switch (b) {
            case 0:
                kk4 kk4Var = wj4Var.h0;
                if (kk4Var != null) {
                    kk4Var.b(wj4Var, i);
                }
                wj4Var.g();
                return;
            case 1:
                wj4Var.G0.add(Integer.valueOf(i));
                return;
            case 2:
                wj4Var.G0.remove(Integer.valueOf(i));
                return;
            default:
                wj4Var.G0.remove(Integer.valueOf(i));
                return;
        }
    }
}
