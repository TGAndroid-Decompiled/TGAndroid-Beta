package defpackage;
public final class cg4 implements Runnable {
    public final byte a;
    public final eg4 b;
    public final int[] c;

    public cg4(eg4 eg4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = eg4Var;
        this.c = iArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        eg4 eg4Var = this.b;
        switch (b) {
            case 0:
                eg4Var.q.add(Integer.valueOf(iArr[0]));
                return;
            default:
                eg4Var.q.remove(Integer.valueOf(iArr[0]));
                return;
        }
    }
}
