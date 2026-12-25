package defpackage;

import org.telegram.ui.Components.s;
public final class h36 implements Runnable {
    public final byte a;
    public final s b;
    public final int c;

    public h36(s sVar, int i, byte b) {
        this.a = b;
        this.b = sVar;
        this.c = i;
    }

    @Override
    public final void run() {
        q36 q36Var;
        byte b = this.a;
        int i = this.c;
        s sVar = this.b;
        switch (b) {
            case 0:
                if (i == sVar.J1 && (q36Var = sVar.a) != null) {
                    ((fo1) q36Var).b.Ld.a(false, true);
                    return;
                }
                return;
            default:
                if (i == sVar.J1) {
                    sVar.v();
                    sVar.setVisibility(4);
                    return;
                }
                return;
        }
    }
}
