package defpackage;
public final class be4 implements Runnable {
    public final byte a;
    public final je4 b;
    public final int c;

    public be4(je4 je4Var, int i, byte b) {
        this.a = b;
        this.b = je4Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        je4 je4Var = this.b;
        switch (b) {
            case 0:
                xe4 xe4Var = je4Var.g0;
                if (xe4Var != null) {
                    xe4Var.b(je4Var, i);
                }
                je4Var.g();
                return;
            case 1:
                je4Var.F0.add(Integer.valueOf(i));
                return;
            case 2:
                je4Var.F0.remove(Integer.valueOf(i));
                return;
            default:
                je4Var.F0.remove(Integer.valueOf(i));
                return;
        }
    }
}
