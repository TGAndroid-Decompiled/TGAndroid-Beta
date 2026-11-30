package defpackage;

import org.telegram.ui.LaunchActivity;
public final class s26 implements g68 {
    public final byte a;
    public final j8a b;

    public s26(j8a j8aVar, byte b) {
        this.a = b;
        this.b = j8aVar;
    }

    @Override
    public final void c(int i) {
        byte b = this.a;
        j8a j8aVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                if (i == 1) {
                    j8aVar.run();
                    return;
                }
                return;
            default:
                if (i == 1) {
                    j8aVar.run();
                    return;
                }
                return;
        }
    }
}
