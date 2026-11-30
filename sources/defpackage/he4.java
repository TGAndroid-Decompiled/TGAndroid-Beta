package defpackage;
public final class he4 implements Runnable {
    public final byte a;
    public final je4 b;
    public final int[] c;

    public he4(je4 je4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = je4Var;
        this.c = iArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        je4 je4Var = this.b;
        switch (b) {
            case 0:
                je4Var.q.add(Integer.valueOf(iArr[0]));
                return;
            default:
                je4Var.q.remove(Integer.valueOf(iArr[0]));
                return;
        }
    }
}
