package defpackage;
public final class eg4 implements Runnable {
    public final byte a;
    public final gg4 b;
    public final int[] c;

    public eg4(gg4 gg4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = gg4Var;
        this.c = iArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        gg4 gg4Var = this.b;
        switch (b) {
            case 0:
                gg4Var.q.add(Integer.valueOf(iArr[0]));
                return;
            default:
                gg4Var.q.remove(Integer.valueOf(iArr[0]));
                return;
        }
    }
}
