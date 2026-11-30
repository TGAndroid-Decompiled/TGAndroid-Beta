package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class uc implements Runnable {
    public final byte a;
    public final id b;

    public uc(id idVar, byte b) {
        this.a = b;
        this.b = idVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        id idVar = this.b;
        switch (b) {
            case 0:
                idVar.dismiss();
                return;
            case 1:
                if (!idVar.isShowing()) {
                    try {
                        idVar.show();
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 2:
                try {
                    idVar.dismiss();
                    return;
                } catch (Exception e) {
                    ed4.g(e, true);
                    return;
                }
            case 3:
                idVar.dismiss();
                return;
            case 4:
                idVar.dismiss();
                return;
            case 5:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                try {
                    idVar.dismiss();
                    return;
                } catch (Exception e2) {
                    ed4.g(e2, true);
                    return;
                }
            default:
                idVar.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    w21 Q = e31.b0(S).Q(2131624012, 36, xd6.M0(2131748298, null));
                    Q.u = true;
                    Q.j();
                    return;
                }
                return;
        }
    }
}
