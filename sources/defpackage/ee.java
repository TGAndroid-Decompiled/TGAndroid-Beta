package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ee implements Runnable {
    public final byte a;
    public final bf b;

    public ee(bf bfVar, byte b) {
        this.a = b;
        this.b = bfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bf bfVar = this.b;
        switch (b) {
            case 0:
                bfVar.dismiss();
                return;
            case 1:
                if (!bfVar.isShowing()) {
                    try {
                        bfVar.show();
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 2:
                int i = bf.n1;
                bfVar.c();
                return;
            case 3:
                try {
                    bfVar.dismiss();
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 4:
                bfVar.dismiss();
                return;
            case 5:
                bfVar.dismiss();
                return;
            case 6:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                    bfVar.dismiss();
                    return;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
            default:
                bfVar.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    c41 Q = j41.b0(T).Q(2131624012, 36, rf6.M0(2131748158, null));
                    Q.u = true;
                    Q.j();
                    return;
                }
                return;
        }
    }
}
