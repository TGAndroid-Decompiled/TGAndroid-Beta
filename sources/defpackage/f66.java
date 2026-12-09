package defpackage;

import org.telegram.ui.LaunchActivity;
public final class f66 implements ua8 {
    public final byte a;
    public final pca b;

    public f66(pca pcaVar, byte b) {
        this.a = b;
        this.b = pcaVar;
    }

    @Override
    public final void d(int i) {
        byte b = this.a;
        pca pcaVar = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                if (i == 1) {
                    pcaVar.run();
                    return;
                }
                return;
            default:
                if (i == 1) {
                    pcaVar.run();
                    return;
                }
                return;
        }
    }
}
