package defpackage;
public final class if4 implements Runnable {
    public final byte a;
    public final kf4 b;
    public final int[] c;

    public if4(kf4 kf4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = kf4Var;
        this.c = iArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        kf4 kf4Var = this.b;
        switch (b) {
            case 0:
                kf4Var.q.add(Integer.valueOf(iArr[0]));
                return;
            default:
                kf4Var.q.remove(Integer.valueOf(iArr[0]));
                return;
        }
    }
}
