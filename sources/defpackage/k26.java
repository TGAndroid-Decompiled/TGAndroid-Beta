package defpackage;

import org.telegram.ui.LaunchActivity;
public final class k26 implements i58 {
    public final byte a;
    public final j7a b;

    public k26(j7a j7aVar, byte b) {
        this.a = b;
        this.b = j7aVar;
    }

    @Override
    public final void c(int i) {
        byte b = this.a;
        j7a j7aVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                if (i == 1) {
                    j7aVar.run();
                    return;
                }
                return;
            default:
                if (i == 1) {
                    j7aVar.run();
                    return;
                }
                return;
        }
    }
}
