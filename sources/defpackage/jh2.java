package defpackage;
public final class jh2 implements Runnable {
    public final byte a;
    public final kh2 b;

    public jh2(kh2 kh2Var, byte b) {
        this.a = b;
        this.b = kh2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kh2 kh2Var = this.b;
        switch (b) {
            case 0:
                va vaVar = kh2Var.a;
                if (vaVar != null) {
                    vaVar.g3.O(true);
                    return;
                }
                return;
            default:
                va vaVar2 = kh2Var.a;
                if (vaVar2 != null) {
                    vaVar2.g3.O(true);
                    return;
                }
                return;
        }
    }
}
