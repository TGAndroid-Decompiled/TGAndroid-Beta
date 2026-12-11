package defpackage;
public final class c13 implements Runnable {
    public final byte a;
    public final je1 b;
    public final rd1 c;

    public c13(je1 je1Var, rd1 rd1Var, byte b) {
        this.a = b;
        this.b = je1Var;
        this.c = rd1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rd1 rd1Var = this.c;
        je1 je1Var = this.b;
        switch (b) {
            case 0:
                je1Var.a(rd1Var);
                return;
            default:
                je1Var.a(rd1Var);
                return;
        }
    }
}
