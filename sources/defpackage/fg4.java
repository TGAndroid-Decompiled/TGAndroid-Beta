package defpackage;
public final class fg4 implements Runnable {
    public final byte a;
    public final hg4 b;
    public final int[] c;

    public fg4(hg4 hg4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = hg4Var;
        this.c = iArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        hg4 hg4Var = this.b;
        switch (b) {
            case 0:
                hg4Var.q.add(Integer.valueOf(iArr[0]));
                return;
            default:
                hg4Var.q.remove(Integer.valueOf(iArr[0]));
                return;
        }
    }
}
