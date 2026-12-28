package defpackage;
public final class vi2 implements Runnable {
    public final byte a;
    public final wi2 b;

    public vi2(wi2 wi2Var, byte b) {
        this.a = b;
        this.b = wi2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wi2 wi2Var = this.b;
        switch (b) {
            case 0:
                xa xaVar = wi2Var.a;
                if (xaVar != null) {
                    xaVar.j3.O(true);
                    return;
                }
                return;
            default:
                xa xaVar2 = wi2Var.a;
                if (xaVar2 != null) {
                    xaVar2.j3.O(true);
                    return;
                }
                return;
        }
    }
}
