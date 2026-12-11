package defpackage;

import org.telegram.ui.LaunchActivity;
public final class u56 implements la8 {
    public final byte a;
    public final ica b;

    public u56(ica icaVar, byte b) {
        this.a = b;
        this.b = icaVar;
    }

    @Override
    public final void d(int i) {
        byte b = this.a;
        ica icaVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.D1;
                if (i == 1) {
                    icaVar.run();
                    return;
                }
                return;
            default:
                if (i == 1) {
                    icaVar.run();
                    return;
                }
                return;
        }
    }
}
