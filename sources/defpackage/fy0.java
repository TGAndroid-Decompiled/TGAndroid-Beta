package defpackage;
public final class fy0 implements Runnable {
    public final byte a;
    public final jta b;

    public fy0(jta jtaVar, byte b) {
        this.a = b;
        this.b = jtaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jta jtaVar = this.b;
        switch (b) {
            case 0:
                jtaVar.a(true);
                return;
            case 1:
                jtaVar.a(true);
                return;
            case 2:
                if (!jtaVar.I && jtaVar.W) {
                    jtaVar.c();
                    return;
                }
                return;
            default:
                jtaVar.a(true);
                return;
        }
    }
}
