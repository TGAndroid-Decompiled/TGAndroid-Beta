package defpackage;
public final class rl2 implements Runnable {
    public final byte a;
    public final sl2 b;

    public rl2(sl2 sl2Var, byte b) {
        this.a = b;
        this.b = sl2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sl2 sl2Var = this.b;
        switch (b) {
            case 0:
                za zaVar = sl2Var.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                    return;
                }
                return;
            default:
                za zaVar2 = sl2Var.a;
                if (zaVar2 != null) {
                    zaVar2.j3.O(true);
                    return;
                }
                return;
        }
    }
}
