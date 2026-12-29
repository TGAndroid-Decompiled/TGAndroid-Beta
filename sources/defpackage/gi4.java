package defpackage;
public final class gi4 implements Runnable {
    public final byte a;
    public final ii4 b;
    public final int[] c;

    public gi4(ii4 ii4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = ii4Var;
        this.c = iArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        ii4 ii4Var = this.b;
        switch (b) {
            case 0:
                ii4Var.q.add(Integer.valueOf(iArr[0]));
                return;
            default:
                ii4Var.q.remove(Integer.valueOf(iArr[0]));
                return;
        }
    }
}
