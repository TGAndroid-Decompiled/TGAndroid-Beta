package defpackage;

import org.telegram.ui.LaunchActivity;
public final class fd6 implements xj8 {
    public final byte a;
    public final ena b;

    public fd6(ena enaVar, byte b) {
        this.a = b;
        this.b = enaVar;
    }

    @Override
    public final void c(int i) {
        byte b = this.a;
        ena enaVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.J1;
                if (i == 1) {
                    enaVar.run();
                    return;
                }
                return;
            default:
                if (i == 1) {
                    enaVar.run();
                    return;
                }
                return;
        }
    }
}
