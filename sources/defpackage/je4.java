package defpackage;
public final class je4 implements Runnable {
    public final byte a;
    public final re4 b;
    public final int c;

    public je4(re4 re4Var, int i, byte b) {
        this.a = b;
        this.b = re4Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        re4 re4Var = this.b;
        switch (b) {
            case 0:
                ff4 ff4Var = re4Var.g0;
                if (ff4Var != null) {
                    ff4Var.b(re4Var, i);
                }
                re4Var.g();
                return;
            case 1:
                re4Var.F0.add(Integer.valueOf(i));
                return;
            case 2:
                re4Var.F0.remove(Integer.valueOf(i));
                return;
            default:
                re4Var.F0.remove(Integer.valueOf(i));
                return;
        }
    }
}
