package defpackage;

import org.telegram.ui.LaunchActivity;
public final class t66 implements rb8 {
    public final byte a;
    public final qda b;

    public t66(qda qdaVar, byte b) {
        this.a = b;
        this.b = qdaVar;
    }

    @Override
    public final void c(int i) {
        byte b = this.a;
        qda qdaVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.D1;
                if (i == 1) {
                    qdaVar.run();
                    return;
                }
                return;
            default:
                if (i == 1) {
                    qdaVar.run();
                    return;
                }
                return;
        }
    }
}
