package defpackage;

import org.telegram.ui.LaunchActivity;
public final class p16 implements y48 {
    public final byte a;
    public final c7a b;

    public p16(c7a c7aVar, byte b) {
        this.a = b;
        this.b = c7aVar;
    }

    @Override
    public final void c(int i) {
        byte b = this.a;
        c7a c7aVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                if (i == 1) {
                    c7aVar.run();
                    return;
                }
                return;
            default:
                if (i == 1) {
                    c7aVar.run();
                    return;
                }
                return;
        }
    }
}
