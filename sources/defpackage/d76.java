package defpackage;

import org.telegram.ui.LaunchActivity;
public final class d76 implements id8 {
    public final byte a;
    public final ofa b;

    public d76(ofa ofaVar, byte b) {
        this.a = b;
        this.b = ofaVar;
    }

    @Override
    public final void c(int i) {
        byte b = this.a;
        ofa ofaVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.G1;
                if (i == 1) {
                    ofaVar.run();
                    return;
                }
                return;
            default:
                if (i == 1) {
                    ofaVar.run();
                    return;
                }
                return;
        }
    }
}
