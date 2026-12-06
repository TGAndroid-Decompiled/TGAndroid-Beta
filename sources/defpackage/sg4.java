package defpackage;
public final class sg4 implements Runnable {
    public final byte a;
    public final ug4 b;
    public final int[] c;

    public sg4(ug4 ug4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = ug4Var;
        this.c = iArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        ug4 ug4Var = this.b;
        switch (b) {
            case 0:
                ug4Var.q.add(Integer.valueOf(iArr[0]));
                return;
            default:
                ug4Var.q.remove(Integer.valueOf(iArr[0]));
                return;
        }
    }
}
