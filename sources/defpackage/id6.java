package defpackage;

import org.telegram.ui.LaunchActivity;
public final class id6 implements sj8 {
    public final byte a;
    public final wma b;

    public id6(wma wmaVar, byte b) {
        this.a = b;
        this.b = wmaVar;
    }

    @Override
    public final void c(int i) {
        byte b = this.a;
        wma wmaVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                if (i == 1) {
                    wmaVar.run();
                    return;
                }
                return;
            default:
                if (i == 1) {
                    wmaVar.run();
                    return;
                }
                return;
        }
    }
}
