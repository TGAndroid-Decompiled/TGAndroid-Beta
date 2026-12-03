package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class bd implements Runnable {
    public final byte a;
    public final pd b;

    public bd(pd pdVar, byte b) {
        this.a = b;
        this.b = pdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pd pdVar = this.b;
        switch (b) {
            case 0:
                pdVar.dismiss();
                return;
            case 1:
                if (!pdVar.isShowing()) {
                    try {
                        pdVar.show();
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 2:
                try {
                    pdVar.dismiss();
                    return;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            case 3:
                pdVar.dismiss();
                return;
            case 4:
                pdVar.dismiss();
                return;
            case 5:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                try {
                    pdVar.dismiss();
                    return;
                } catch (Exception e2) {
                    ue4.g(e2, true);
                    return;
                }
            default:
                pdVar.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    t31 Q = b41.b0(S).Q(2131624012, 36, of6.M0(2131748295, null));
                    Q.u = true;
                    Q.j();
                    return;
                }
                return;
        }
    }
}
