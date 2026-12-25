package defpackage;

import org.telegram.ui.LaunchActivity;
public final class nd6 implements vi8 {
    public final byte a;
    public final ema b;

    public nd6(ema emaVar, byte b) {
        this.a = b;
        this.b = emaVar;
    }

    @Override
    public final void c(int i) {
        byte b = this.a;
        ema emaVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                if (i == 1) {
                    emaVar.run();
                    return;
                }
                return;
            default:
                if (i == 1) {
                    emaVar.run();
                    return;
                }
                return;
        }
    }
}
