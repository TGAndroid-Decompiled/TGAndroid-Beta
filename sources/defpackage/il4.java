package defpackage;
public final class il4 implements Runnable {
    public final byte a;
    public final nl4 b;
    public final ak9 c;

    public il4(nl4 nl4Var, ak9 ak9Var, byte b) {
        this.a = b;
        this.b = nl4Var;
        this.c = ak9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ak9 ak9Var = this.c;
        nl4 nl4Var = this.b;
        nl4Var.getClass();
        switch (b) {
            case 0:
                gl.e3(new il4(nl4Var, ak9Var, (byte) 1), 320L);
                return;
            default:
                ak9Var.a(new ik3(nl4Var, (byte) 9));
                return;
        }
    }
}
