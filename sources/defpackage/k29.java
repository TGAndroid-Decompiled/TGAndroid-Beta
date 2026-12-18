package defpackage;
public final class k29 implements Runnable {
    public final byte a;
    public final p29 b;

    public k29(p29 p29Var, byte b) {
        this.a = b;
        this.b = p29Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        p29 p29Var = this.b;
        switch (b) {
            case 0:
                rn2 rn2Var = p29Var.h;
                if (rn2Var != null) {
                    rn2Var.close();
                    return;
                }
                return;
            default:
                p29Var.a();
                return;
        }
    }
}
