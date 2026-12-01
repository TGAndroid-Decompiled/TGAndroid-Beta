package defpackage;
public final class jf4 implements Runnable {
    public final byte a;
    public final lf4 b;
    public final int[] c;

    public jf4(lf4 lf4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = lf4Var;
        this.c = iArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        lf4 lf4Var = this.b;
        switch (b) {
            case 0:
                lf4Var.q.add(Integer.valueOf(iArr[0]));
                return;
            default:
                lf4Var.q.remove(Integer.valueOf(iArr[0]));
                return;
        }
    }
}
