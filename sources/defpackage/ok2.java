package defpackage;
public final class ok2 implements Runnable {
    public final byte a;
    public final pk2 b;

    public ok2(pk2 pk2Var, byte b) {
        this.a = b;
        this.b = pk2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pk2 pk2Var = this.b;
        switch (b) {
            case 0:
                za zaVar = pk2Var.a;
                if (zaVar != null) {
                    zaVar.k3.O(true);
                    return;
                }
                return;
            default:
                za zaVar2 = pk2Var.a;
                if (zaVar2 != null) {
                    zaVar2.k3.O(true);
                    return;
                }
                return;
        }
    }
}
