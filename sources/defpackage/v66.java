package defpackage;

import org.telegram.ui.LaunchActivity;
public final class v66 implements tb8 {
    public final byte a;
    public final sda b;

    public v66(sda sdaVar, byte b) {
        this.a = b;
        this.b = sdaVar;
    }

    @Override
    public final void c(int i) {
        byte b = this.a;
        sda sdaVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.D1;
                if (i == 1) {
                    sdaVar.run();
                    return;
                }
                return;
            default:
                if (i == 1) {
                    sdaVar.run();
                    return;
                }
                return;
        }
    }
}
