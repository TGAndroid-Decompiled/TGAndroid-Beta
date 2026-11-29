package defpackage;
public final class ii2 implements Runnable {
    public final byte a;
    public final ji2 b;

    public ii2(ji2 ji2Var, byte b) {
        this.a = b;
        this.b = ji2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ji2 ji2Var = this.b;
        switch (b) {
            case 0:
                wa waVar = ji2Var.a;
                if (waVar != null) {
                    waVar.g3.O(true);
                    return;
                }
                return;
            default:
                wa waVar2 = ji2Var.a;
                if (waVar2 != null) {
                    waVar2.g3.O(true);
                    return;
                }
                return;
        }
    }
}
