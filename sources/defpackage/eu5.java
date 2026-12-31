package defpackage;

import org.telegram.ui.Components.s;
public final class eu5 implements Runnable {
    public final byte a;
    public final s b;
    public final int c;

    public eu5(s sVar, int i, byte b) {
        this.a = b;
        this.b = sVar;
        this.c = i;
    }

    @Override
    public final void run() {
        ou5 ou5Var;
        byte b = this.a;
        int i = this.c;
        s sVar = this.b;
        switch (b) {
            case 0:
                if (i == sVar.K1 && (ou5Var = sVar.a) != null) {
                    ((xl1) ou5Var).b.Md.a(false, true);
                    return;
                }
                return;
            default:
                if (i == sVar.K1) {
                    sVar.v();
                    sVar.setVisibility(4);
                    return;
                }
                return;
        }
    }
}
