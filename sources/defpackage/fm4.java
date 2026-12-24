package defpackage;
public final class fm4 implements Runnable {
    public final byte a;
    public final hm4 b;
    public final int[] c;

    public fm4(hm4 hm4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = hm4Var;
        this.c = iArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        hm4 hm4Var = this.b;
        switch (b) {
            case 0:
                hm4Var.q.add(Integer.valueOf(iArr[0]));
                return;
            default:
                hm4Var.q.remove(Integer.valueOf(iArr[0]));
                return;
        }
    }
}
