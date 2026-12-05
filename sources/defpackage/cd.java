package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class cd implements Runnable {
    public final byte a;
    public final qd b;

    public cd(qd qdVar, byte b) {
        this.a = b;
        this.b = qdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qd qdVar = this.b;
        switch (b) {
            case 0:
                qdVar.dismiss();
                return;
            case 1:
                if (!qdVar.isShowing()) {
                    try {
                        qdVar.show();
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 2:
                try {
                    qdVar.dismiss();
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            case 3:
                qdVar.dismiss();
                return;
            case 4:
                qdVar.dismiss();
                return;
            case 5:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                try {
                    qdVar.dismiss();
                    return;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                    return;
                }
            default:
                qdVar.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    u31 Q = c41.b0(S).Q(2131624012, 36, ag6.M0(2131748295, null));
                    Q.u = true;
                    Q.j();
                    return;
                }
                return;
        }
    }
}
