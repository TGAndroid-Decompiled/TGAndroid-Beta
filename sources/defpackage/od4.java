package defpackage;
public final class od4 implements Runnable {
    public final byte a;
    public final wd4 b;
    public final int c;

    public od4(wd4 wd4Var, int i, byte b) {
        this.a = b;
        this.b = wd4Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        wd4 wd4Var = this.b;
        switch (b) {
            case 0:
                je4 je4Var = wd4Var.f0;
                if (je4Var != null) {
                    je4Var.b(wd4Var, i);
                }
                wd4Var.i();
                return;
            case 1:
                wd4Var.C0.add(Integer.valueOf(i));
                return;
            case 2:
                wd4Var.C0.remove(Integer.valueOf(i));
                return;
            default:
                wd4Var.C0.remove(Integer.valueOf(i));
                return;
        }
    }
}
