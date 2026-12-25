package defpackage;
public final class dm4 implements Runnable {
    public final byte a;
    public final fm4 b;
    public final int[] c;

    public dm4(fm4 fm4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = fm4Var;
        this.c = iArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        fm4 fm4Var = this.b;
        switch (b) {
            case 0:
                fm4Var.q.add(Integer.valueOf(iArr[0]));
                return;
            default:
                fm4Var.q.remove(Integer.valueOf(iArr[0]));
                return;
        }
    }
}
