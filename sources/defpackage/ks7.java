package defpackage;
public final class ks7 implements Runnable {
    public final byte a;
    public final mt7 b;
    public final int c;

    public ks7(mt7 mt7Var, int i, byte b) {
        this.a = b;
        this.b = mt7Var;
        this.c = i;
    }

    @Override
    public final void run() {
        ht7 ht7Var;
        byte b = this.a;
        int i = this.c;
        mt7 mt7Var = this.b;
        switch (b) {
            case 0:
                mt7Var.X1(i);
                return;
            case 1:
                if (!mt7Var.h && (ht7Var = mt7Var.b[i].g) != null) {
                    ht7Var.post(new ks7(mt7Var, i, (byte) 2));
                    return;
                }
                return;
            case 2:
                mt7Var.C1(i);
                return;
            case 3:
                mt7Var.E1(i);
                mt7Var.C1(i);
                mt7Var.X1(i);
                return;
            default:
                mt7Var.E1(i);
                mt7Var.C1(i);
                mt7Var.f2();
                mt7Var.c2(i, false);
                return;
        }
    }
}
