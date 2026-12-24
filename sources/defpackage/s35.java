package defpackage;
public final class s35 implements Runnable {
    public final byte a;
    public final u35 b;
    public final boolean c;

    public s35(u35 u35Var, boolean z, byte b) {
        this.a = b;
        this.b = u35Var;
        this.c = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.c;
        u35 u35Var = this.b;
        switch (b) {
            case 0:
                if (!z) {
                    u35Var.H.setVisibility(8);
                    return;
                }
                return;
            default:
                if (!z) {
                    u35Var.w.setVisibility(8);
                    return;
                }
                return;
        }
    }
}
