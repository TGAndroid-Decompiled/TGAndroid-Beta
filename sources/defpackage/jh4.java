package defpackage;
public final class jh4 implements Runnable {
    public final byte a;
    public final lh4 b;
    public final int[] c;

    public jh4(lh4 lh4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = lh4Var;
        this.c = iArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        lh4 lh4Var = this.b;
        switch (b) {
            case 0:
                lh4Var.q.add(Integer.valueOf(iArr[0]));
                return;
            default:
                lh4Var.q.remove(Integer.valueOf(iArr[0]));
                return;
        }
    }
}
