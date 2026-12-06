package defpackage;
public final class b95 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final d95 c;
    public final mp7 d;

    public b95(boolean[] zArr, d95 d95Var, mp7 mp7Var, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = d95Var;
        this.d = mp7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mp7 mp7Var = this.d;
        d95 d95Var = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                if (!zArr[0]) {
                    if (d95Var.m) {
                        ul.f3(this, 1000L);
                        return;
                    } else {
                        mp7Var.dismiss();
                        return;
                    }
                }
                return;
            default:
                if (!zArr[0]) {
                    if (d95Var.m) {
                        ul.f3(this, 1000L);
                        return;
                    } else {
                        mp7Var.dismiss();
                        return;
                    }
                }
                return;
        }
    }
}
