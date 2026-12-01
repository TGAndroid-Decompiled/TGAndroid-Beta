package defpackage;

import org.telegram.ui.LaunchActivity;
public final class q36 implements j78 {
    public final byte a;
    public final m9a b;

    public q36(m9a m9aVar, byte b) {
        this.a = b;
        this.b = m9aVar;
    }

    @Override
    public final void c(int i) {
        byte b = this.a;
        m9a m9aVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                if (i == 1) {
                    m9aVar.run();
                    return;
                }
                return;
            default:
                if (i == 1) {
                    m9aVar.run();
                    return;
                }
                return;
        }
    }
}
