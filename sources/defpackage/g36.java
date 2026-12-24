package defpackage;

import org.telegram.ui.Components.s;
public final class g36 implements Runnable {
    public final byte a;
    public final s b;
    public final int c;

    public g36(s sVar, int i, byte b) {
        this.a = b;
        this.b = sVar;
        this.c = i;
    }

    @Override
    public final void run() {
        t36 t36Var;
        byte b = this.a;
        int i = this.c;
        s sVar = this.b;
        switch (b) {
            case 0:
                if (i == sVar.G1 && (t36Var = sVar.a) != null) {
                    ((ho1) t36Var).b.Ld.a(false, true);
                    return;
                }
                return;
            default:
                if (i == sVar.G1) {
                    sVar.v();
                    sVar.setVisibility(4);
                    return;
                }
                return;
        }
    }
}
