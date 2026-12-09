package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class fd implements Runnable {
    public final byte a;
    public final de b;

    public fd(de deVar, byte b) {
        this.a = b;
        this.b = deVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        de deVar = this.b;
        switch (b) {
            case 0:
                deVar.dismiss();
                return;
            case 1:
                if (!deVar.isShowing()) {
                    try {
                        deVar.show();
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 2:
                int i = de.k1;
                deVar.c();
                return;
            case 3:
                try {
                    deVar.dismiss();
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 4:
                deVar.dismiss();
                return;
            case 5:
                deVar.dismiss();
                return;
            case 6:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                try {
                    deVar.dismiss();
                    return;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    return;
                }
            default:
                deVar.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    e41 Q = m41.b0(S).Q(2131624012, 36, kh6.M0(2131748287, null));
                    Q.u = true;
                    Q.j();
                    return;
                }
                return;
        }
    }
}
