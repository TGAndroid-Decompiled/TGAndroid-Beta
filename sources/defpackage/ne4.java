package defpackage;
public final class ne4 implements Runnable {
    public final byte a;
    public final pe4 b;
    public final int[] c;

    public ne4(pe4 pe4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = pe4Var;
        this.c = iArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        pe4 pe4Var = this.b;
        switch (b) {
            case 0:
                pe4Var.q.add(Integer.valueOf(iArr[0]));
                return;
            default:
                pe4Var.q.remove(Integer.valueOf(iArr[0]));
                return;
        }
    }
}
