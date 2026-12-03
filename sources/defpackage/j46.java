package defpackage;

import org.telegram.ui.LaunchActivity;
public final class j46 implements z78 {
    public final byte a;
    public final baa b;

    public j46(baa baaVar, byte b) {
        this.a = b;
        this.b = baaVar;
    }

    @Override
    public final void c(int i) {
        byte b = this.a;
        baa baaVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                if (i == 1) {
                    baaVar.run();
                    return;
                }
                return;
            default:
                if (i == 1) {
                    baaVar.run();
                    return;
                }
                return;
        }
    }
}
