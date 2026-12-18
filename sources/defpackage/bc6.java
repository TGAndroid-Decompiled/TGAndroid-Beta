package defpackage;

import org.telegram.ui.LaunchActivity;
public final class bc6 implements ki8 {
    public final byte a;
    public final nla b;

    public bc6(nla nlaVar, byte b) {
        this.a = b;
        this.b = nlaVar;
    }

    @Override
    public final void c(int i) {
        byte b = this.a;
        nla nlaVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.G1;
                if (i == 1) {
                    nlaVar.run();
                    return;
                }
                return;
            default:
                if (i == 1) {
                    nlaVar.run();
                    return;
                }
                return;
        }
    }
}
