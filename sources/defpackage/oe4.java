package defpackage;
public final class oe4 implements Runnable {
    public final byte a;
    public final qe4 b;
    public final int[] c;

    public oe4(qe4 qe4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = qe4Var;
        this.c = iArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        qe4 qe4Var = this.b;
        switch (b) {
            case 0:
                qe4Var.q.add(Integer.valueOf(iArr[0]));
                return;
            default:
                qe4Var.q.remove(Integer.valueOf(iArr[0]));
                return;
        }
    }
}
