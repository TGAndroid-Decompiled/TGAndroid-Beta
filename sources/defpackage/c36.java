package defpackage;

import org.telegram.ui.Components.s;
public final class c36 implements Runnable {
    public final byte a;
    public final s b;
    public final int c;

    public c36(s sVar, int i, byte b) {
        this.a = b;
        this.b = sVar;
        this.c = i;
    }

    @Override
    public final void run() {
        l36 l36Var;
        byte b = this.a;
        int i = this.c;
        s sVar = this.b;
        switch (b) {
            case 0:
                if (i == sVar.J1 && (l36Var = sVar.a) != null) {
                    ((bo1) l36Var).b.Md.a(false, true);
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
