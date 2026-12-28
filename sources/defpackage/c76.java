package defpackage;

import org.telegram.ui.LaunchActivity;
public final class c76 implements mb8 {
    public final byte a;
    public final uca b;

    public c76(uca ucaVar, byte b) {
        this.a = b;
        this.b = ucaVar;
    }

    @Override
    public final void d(int i) {
        byte b = this.a;
        uca ucaVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                if (i == 1) {
                    ucaVar.run();
                    return;
                }
                return;
            default:
                if (i == 1) {
                    ucaVar.run();
                    return;
                }
                return;
        }
    }
}
