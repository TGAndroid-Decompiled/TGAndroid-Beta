package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class fd implements Runnable {
    public final byte a;
    public final ee b;

    public fd(ee eeVar, byte b) {
        this.a = b;
        this.b = eeVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ee eeVar = this.b;
        switch (b) {
            case 0:
                eeVar.dismiss();
                return;
            case 1:
                if (!eeVar.isShowing()) {
                    try {
                        eeVar.show();
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 2:
                int i = ee.n1;
                eeVar.c();
                return;
            case 3:
                try {
                    eeVar.dismiss();
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 4:
                eeVar.dismiss();
                return;
            case 5:
                eeVar.dismiss();
                return;
            case 6:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                    eeVar.dismiss();
                    return;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
            default:
                eeVar.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    w41 Q = d51.b0(S).Q(2131624012, 36, on6.M0(2131748234, null));
                    Q.u = true;
                    Q.j();
                    return;
                }
                return;
        }
    }
}
