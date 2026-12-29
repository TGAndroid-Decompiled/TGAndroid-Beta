package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ce implements Runnable {
    public final byte a;
    public final ze b;

    public ce(ze zeVar, byte b) {
        this.a = b;
        this.b = zeVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ze zeVar = this.b;
        switch (b) {
            case 0:
                zeVar.dismiss();
                return;
            case 1:
                if (!zeVar.isShowing()) {
                    try {
                        zeVar.show();
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 2:
                int i = ze.n1;
                zeVar.c();
                return;
            case 3:
                try {
                    zeVar.dismiss();
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 4:
                zeVar.dismiss();
                return;
            case 5:
                zeVar.dismiss();
                return;
            case 6:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                    zeVar.dismiss();
                    return;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
            default:
                zeVar.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    o41 Q = v41.b0(T).Q(2131624012, 36, fj6.M0(2131748158, null));
                    Q.u = true;
                    Q.j();
                    return;
                }
                return;
        }
    }
}
