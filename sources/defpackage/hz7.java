package defpackage;
public final class hz7 implements Runnable {
    public final byte a;
    public final kz7 b;

    public hz7(kz7 kz7Var, byte b) {
        this.a = b;
        this.b = kz7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kz7 kz7Var = this.b;
        switch (b) {
            case 0:
                kz7Var.c = null;
                ui4 ui4Var = kz7Var.a;
                if (ui4Var != null) {
                    ui4Var.v();
                    return;
                }
                return;
            default:
                kz7Var.b();
                return;
        }
    }
}
