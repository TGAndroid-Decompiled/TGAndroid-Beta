package defpackage;

import org.telegram.ui.LaunchActivity;
public final class p36 implements g78 {
    public final byte a;
    public final j9a b;

    public p36(j9a j9aVar, byte b) {
        this.a = b;
        this.b = j9aVar;
    }

    @Override
    public final void c(int i) {
        byte b = this.a;
        j9a j9aVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                if (i == 1) {
                    j9aVar.run();
                    return;
                }
                return;
            default:
                if (i == 1) {
                    j9aVar.run();
                    return;
                }
                return;
        }
    }
}
