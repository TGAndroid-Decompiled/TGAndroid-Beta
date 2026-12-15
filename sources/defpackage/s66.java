package defpackage;

import org.telegram.ui.LaunchActivity;
public final class s66 implements qb8 {
    public final byte a;
    public final pda b;

    public s66(pda pdaVar, byte b) {
        this.a = b;
        this.b = pdaVar;
    }

    @Override
    public final void c(int i) {
        byte b = this.a;
        pda pdaVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.D1;
                if (i == 1) {
                    pdaVar.run();
                    return;
                }
                return;
            default:
                if (i == 1) {
                    pdaVar.run();
                    return;
                }
                return;
        }
    }
}
