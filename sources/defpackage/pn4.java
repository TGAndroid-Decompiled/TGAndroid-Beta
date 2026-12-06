package defpackage;
public final class pn4 implements Runnable {
    public final byte a;
    public final un4 b;
    public final ax9 c;

    public pn4(un4 un4Var, ax9 ax9Var, byte b) {
        this.a = b;
        this.b = un4Var;
        this.c = ax9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ax9 ax9Var = this.c;
        un4 un4Var = this.b;
        un4Var.getClass();
        switch (b) {
            case 0:
                ul.f3(new pn4(un4Var, ax9Var, (byte) 1), 320L);
                return;
            default:
                ax9Var.a(new cm3(un4Var, (byte) 9));
                return;
        }
    }
}
