package defpackage;

import org.telegram.ui.LaunchActivity;
public final class f76 implements gd8 {
    public final byte a;
    public final oea b;

    public f76(oea oeaVar, byte b) {
        this.a = b;
        this.b = oeaVar;
    }

    @Override
    public final void d(int i) {
        byte b = this.a;
        oea oeaVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                if (i == 1) {
                    oeaVar.run();
                    return;
                }
                return;
            default:
                if (i == 1) {
                    oeaVar.run();
                    return;
                }
                return;
        }
    }
}
