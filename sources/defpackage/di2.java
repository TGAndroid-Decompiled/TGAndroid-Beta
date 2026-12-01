package defpackage;
public final class di2 implements Runnable {
    public final byte a;
    public final ei2 b;

    public di2(ei2 ei2Var, byte b) {
        this.a = b;
        this.b = ei2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ei2 ei2Var = this.b;
        switch (b) {
            case 0:
                va vaVar = ei2Var.a;
                if (vaVar != null) {
                    vaVar.g3.O(true);
                    return;
                }
                return;
            default:
                va vaVar2 = ei2Var.a;
                if (vaVar2 != null) {
                    vaVar2.g3.O(true);
                    return;
                }
                return;
        }
    }
}
