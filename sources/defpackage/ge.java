package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ge implements Runnable {
    public final byte a;
    public final ef b;

    public ge(ef efVar, byte b) {
        this.a = b;
        this.b = efVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ef efVar = this.b;
        switch (b) {
            case 0:
                efVar.dismiss();
                return;
            case 1:
                if (!efVar.isShowing()) {
                    try {
                        efVar.show();
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 2:
                int i = ef.n1;
                efVar.c();
                return;
            case 3:
                try {
                    efVar.dismiss();
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 4:
                efVar.dismiss();
                return;
            case 5:
                efVar.dismiss();
                return;
            case 6:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                    efVar.dismiss();
                    return;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return;
                }
            default:
                efVar.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    w51 Q = d61.b0(T).Q(2131624012, 36, xo6.M0(2131748188, null));
                    Q.u = true;
                    Q.j();
                    return;
                }
                return;
        }
    }
}
