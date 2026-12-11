package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ed implements Runnable {
    public final byte a;
    public final ce b;

    public ed(ce ceVar, byte b) {
        this.a = b;
        this.b = ceVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ce ceVar = this.b;
        switch (b) {
            case 0:
                ceVar.dismiss();
                return;
            case 1:
                if (!ceVar.isShowing()) {
                    try {
                        ceVar.show();
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 2:
                int i = ce.k1;
                ceVar.c();
                return;
            case 3:
                try {
                    ceVar.dismiss();
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            case 4:
                ceVar.dismiss();
                return;
            case 5:
                ceVar.dismiss();
                return;
            case 6:
                ConcurrentHashMap concurrentHashMap = MediaController.J1;
                try {
                    ceVar.dismiss();
                    return;
                } catch (Exception e2) {
                    lf4.g(e2, true);
                    return;
                }
            default:
                ceVar.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    e41 Q = m41.b0(S).Q(2131624012, 36, jh6.M0(2131748279, null));
                    Q.u = true;
                    Q.j();
                    return;
                }
                return;
        }
    }
}
