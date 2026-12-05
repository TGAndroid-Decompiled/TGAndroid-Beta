package defpackage;
public final class og4 implements Runnable {
    public final byte a;
    public final qg4 b;
    public final int[] c;

    public og4(qg4 qg4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = qg4Var;
        this.c = iArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        qg4 qg4Var = this.b;
        switch (b) {
            case 0:
                qg4Var.q.add(Integer.valueOf(iArr[0]));
                return;
            default:
                qg4Var.q.remove(Integer.valueOf(iArr[0]));
                return;
        }
    }
}
