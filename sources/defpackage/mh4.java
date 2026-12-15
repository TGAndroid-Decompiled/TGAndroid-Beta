package defpackage;
public final class mh4 implements Runnable {
    public final byte a;
    public final oh4 b;
    public final int[] c;

    public mh4(oh4 oh4Var, int[] iArr, byte b) {
        this.a = b;
        this.b = oh4Var;
        this.c = iArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int[] iArr = this.c;
        oh4 oh4Var = this.b;
        switch (b) {
            case 0:
                oh4Var.q.add(Integer.valueOf(iArr[0]));
                return;
            default:
                oh4Var.q.remove(Integer.valueOf(iArr[0]));
                return;
        }
    }
}
