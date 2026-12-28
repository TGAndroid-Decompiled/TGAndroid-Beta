package defpackage;
public final class nc5 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final pc5 c;
    public final or7 d;

    public nc5(boolean[] zArr, pc5 pc5Var, or7 or7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = pc5Var;
        this.d = or7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        or7 or7Var = this.d;
        pc5 pc5Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (pc5Var.m) {
                        nm.i3(this, 1000L);
                        return;
                    } else {
                        or7Var.dismiss();
                        return;
                    }
                }
                return;
            default:
                if (!zArr[0]) {
                    if (pc5Var.m) {
                        nm.i3(this, 1000L);
                        return;
                    } else {
                        or7Var.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
