package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ud implements Runnable {
    public final byte a;
    public final ie b;

    public ud(ie ieVar, byte b) {
        this.a = b;
        this.b = ieVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ie ieVar = this.b;
        switch (b) {
            case 0:
                ieVar.dismiss();
                return;
            case 1:
                if (!ieVar.isShowing()) {
                    try {
                        ieVar.show();
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 2:
                try {
                    ieVar.dismiss();
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 3:
                ieVar.dismiss();
                return;
            case 4:
                ieVar.dismiss();
                return;
            case 5:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                try {
                    ieVar.dismiss();
                    return;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
            default:
                ieVar.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    v31 Q = d41.b0(S).Q(2131624012, 36, nd6.M0(2131748274, null));
                    Q.u = true;
                    Q.j();
                    return;
                }
                return;
        }
    }
}
