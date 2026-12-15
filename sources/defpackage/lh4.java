package defpackage;
public final class lh4 implements Runnable {
    public final byte a;
    public final nh4 b;
    public final int[] c;

    public lh4(nh4 nh4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = nh4Var;
        this.c = iArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        nh4 nh4Var = this.b;
        switch (b) {
            case 0:
                nh4Var.q.add(Integer.valueOf(iArr[0]));
                return;
            default:
                nh4Var.q.remove(Integer.valueOf(iArr[0]));
                return;
        }
    }
}
