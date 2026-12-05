package defpackage;

import org.telegram.ui.LaunchActivity;
public final class u46 implements i98 {
    public final byte a;
    public final kba b;

    public u46(kba kbaVar, byte b) {
        this.a = b;
        this.b = kbaVar;
    }

    @Override
    public final void c(int i) {
        byte b = this.a;
        kba kbaVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                if (i == 1) {
                    kbaVar.run();
                    return;
                }
                return;
            default:
                if (i == 1) {
                    kbaVar.run();
                    return;
                }
                return;
        }
    }
}
