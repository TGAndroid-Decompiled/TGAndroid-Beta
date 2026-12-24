package defpackage;
public final class jb7 implements Runnable {
    public final byte a;
    public final ac7 b;

    public jb7(ac7 ac7Var, byte b) {
        this.a = b;
        this.b = ac7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ac7 ac7Var = this.b;
        switch (b) {
            case 0:
                ac7Var.m0(new jb7(ac7Var, (byte) 1));
                return;
            default:
                ac7Var.p0();
                return;
        }
    }
}
