package defpackage;
public final class dp4 implements Runnable {
    public final byte a;
    public final ip4 b;
    public final mo9 c;

    public dp4(ip4 ip4Var, mo9 mo9Var, byte b) {
        this.a = b;
        this.b = ip4Var;
        this.c = mo9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mo9 mo9Var = this.c;
        ip4 ip4Var = this.b;
        ip4Var.getClass();
        switch (b) {
            case 0:
                nm.i3(new dp4(ip4Var, mo9Var, (byte) 1), 320L);
                return;
            default:
                mo9Var.a(new en3(ip4Var, (byte) 9));
                return;
        }
    }
}
