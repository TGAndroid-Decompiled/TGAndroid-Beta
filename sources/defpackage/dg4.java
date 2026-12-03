package defpackage;
public final class dg4 implements Runnable {
    public final byte a;
    public final fg4 b;
    public final int[] c;

    public dg4(fg4 fg4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = fg4Var;
        this.c = iArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        fg4 fg4Var = this.b;
        switch (b) {
            case 0:
                fg4Var.q.add(Integer.valueOf(iArr[0]));
                return;
            default:
                fg4Var.q.remove(Integer.valueOf(iArr[0]));
                return;
        }
    }
}
