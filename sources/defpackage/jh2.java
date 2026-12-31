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
                za zaVar = kh2Var.a;
                if (zaVar != null) {
                    zaVar.j3.O(true);
                    return;
                }
                return;
            default:
                za zaVar2 = kh2Var.a;
                if (zaVar2 != null) {
                    zaVar2.j3.O(true);
                    return;
                }
                return;
        }
    }
}
