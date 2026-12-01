package defpackage;
public final class je0 implements Runnable {
    public final byte a;
    public final pw4 b;
    public final Object c;

    public je0(pw4 pw4Var, Object obj, byte b) {
        this.a = b;
        this.b = pw4Var;
        this.c = obj;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        pw4 pw4Var = this.b;
        switch (b) {
            case 0:
                if (pw4Var.a == 0) {
                    pw4Var.t(obj);
                    return;
                }
                return;
            default:
                int i = pw4Var.a - 1;
                pw4Var.a = i;
                if (i == 0) {
                    pw4Var.t(obj);
                    return;
                }
                return;
        }
    }
}
