package defpackage;
public final class qi2 implements Runnable {
    public final byte a;
    public final ri2 b;

    public qi2(ri2 ri2Var, byte b) {
        this.a = b;
        this.b = ri2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ri2 ri2Var = this.b;
        switch (b) {
            case 0:
                wa waVar = ri2Var.a;
                if (waVar != null) {
                    waVar.g3.O(true);
                    return;
                }
                return;
            default:
                wa waVar2 = ri2Var.a;
                if (waVar2 != null) {
                    waVar2.g3.O(true);
                    return;
                }
                return;
        }
    }
}
