package defpackage;
public final class ei9 implements Runnable {
    public final byte a;
    public final fi9 b;

    public ei9(fi9 fi9Var, byte b) {
        this.a = b;
        this.b = fi9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fi9 fi9Var = this.b;
        switch (b) {
            case 0:
                hi9 hi9Var = fi9Var.b.d;
                if (hi9Var != null) {
                    hi9Var.postRunnable(hi9Var.x);
                    return;
                }
                return;
            case 1:
                hi9 hi9Var2 = fi9Var.b.d;
                if (hi9Var2 != null) {
                    hi9Var2.postRunnable(hi9Var2.x);
                    return;
                }
                return;
            default:
                ji9 ji9Var = fi9Var.b;
                hi9 hi9Var3 = ji9Var.d;
                hi9Var3.getClass();
                hi9Var3.postRunnable(new gi9(hi9Var3, (byte) 1));
                ji9Var.d = null;
                return;
        }
    }
}
