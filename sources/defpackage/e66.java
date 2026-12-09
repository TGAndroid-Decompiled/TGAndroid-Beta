package defpackage;

import org.telegram.ui.LaunchActivity;
public final class e66 implements glc {
    public final byte a;
    public final pca b;

    public e66(pca pcaVar, byte b) {
        this.a = b;
        this.b = pcaVar;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        pca pcaVar = this.b;
        String str = (String) obj;
        switch (b) {
            case 0:
                String str2 = LaunchActivity.C1;
                if (pcaVar != null && "paid".equals(str)) {
                    pcaVar.run();
                    return;
                }
                return;
            default:
                if (pcaVar != null && "paid".equals(str)) {
                    pcaVar.run();
                    return;
                }
                return;
        }
    }
}
