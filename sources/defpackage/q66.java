package defpackage;

import org.telegram.ui.LaunchActivity;
public final class q66 implements nb8 {
    public final byte a;
    public final mda b;

    public q66(mda mdaVar, byte b) {
        this.a = b;
        this.b = mdaVar;
    }

    @Override
    public final void c(int i) {
        byte b = this.a;
        mda mdaVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.D1;
                if (i == 1) {
                    mdaVar.run();
                    return;
                }
                return;
            default:
                if (i == 1) {
                    mdaVar.run();
                    return;
                }
                return;
        }
    }
}
