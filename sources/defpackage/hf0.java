package defpackage;
public final class hf0 implements Runnable {
    public final byte a;
    public final ay4 b;
    public final Object c;

    public hf0(ay4 ay4Var, Object obj, byte b) {
        this.a = b;
        this.b = ay4Var;
        this.c = obj;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        ay4 ay4Var = this.b;
        switch (b) {
            case 0:
                if (ay4Var.a == 0) {
                    ay4Var.t(obj);
                    return;
                }
                return;
            default:
                int i = ay4Var.a - 1;
                ay4Var.a = i;
                if (i == 0) {
                    ay4Var.t(obj);
                    return;
                }
                return;
        }
    }
}
