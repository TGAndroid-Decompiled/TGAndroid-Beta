package defpackage;

import org.telegram.ui.LaunchActivity;
public final class p36 implements k78 {
    public final byte a;
    public final n9a b;

    public p36(n9a n9aVar, byte b) {
        this.a = b;
        this.b = n9aVar;
    }

    @Override
    public final void c(int i) {
        byte b = this.a;
        n9a n9aVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                if (i == 1) {
                    n9aVar.run();
                    return;
                }
                return;
            default:
                if (i == 1) {
                    n9aVar.run();
                    return;
                }
                return;
        }
    }
}
