package defpackage;
public final class kh2 implements Runnable {
    public final byte a;
    public final lh2 b;

    public kh2(lh2 lh2Var, byte b) {
        this.a = b;
        this.b = lh2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lh2 lh2Var = this.b;
        switch (b) {
            case 0:
                wa waVar = lh2Var.a;
                if (waVar != null) {
                    waVar.g3.O(true);
                    return;
                }
                return;
            default:
                wa waVar2 = lh2Var.a;
                if (waVar2 != null) {
                    waVar2.g3.O(true);
                    return;
                }
                return;
        }
    }
}
