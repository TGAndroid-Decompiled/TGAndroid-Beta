package defpackage;
public final class vg4 implements Runnable {
    public final byte a;
    public final xg4 b;
    public final int[] c;

    public vg4(xg4 xg4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = xg4Var;
        this.c = iArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        xg4 xg4Var = this.b;
        switch (b) {
            case 0:
                xg4Var.q.add(Integer.valueOf(iArr[0]));
                return;
            default:
                xg4Var.q.remove(Integer.valueOf(iArr[0]));
                return;
        }
    }
}
