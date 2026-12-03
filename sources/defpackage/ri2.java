package defpackage;
public final class ri2 implements Runnable {
    public final byte a;
    public final si2 b;

    public ri2(si2 si2Var, byte b) {
        this.a = b;
        this.b = si2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        si2 si2Var = this.b;
        switch (b) {
            case 0:
                wa waVar = si2Var.a;
                if (waVar != null) {
                    waVar.g3.O(true);
                    return;
                }
                return;
            default:
                wa waVar2 = si2Var.a;
                if (waVar2 != null) {
                    waVar2.g3.O(true);
                    return;
                }
                return;
        }
    }
}
