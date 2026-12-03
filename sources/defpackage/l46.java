package defpackage;

import org.telegram.ui.LaunchActivity;
public final class l46 implements a88 {
    public final byte a;
    public final caa b;

    public l46(caa caaVar, byte b) {
        this.a = b;
        this.b = caaVar;
    }

    @Override
    public final void c(int i) {
        byte b = this.a;
        caa caaVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                if (i == 1) {
                    caaVar.run();
                    return;
                }
                return;
            default:
                if (i == 1) {
                    caaVar.run();
                    return;
                }
                return;
        }
    }
}
