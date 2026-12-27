package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ge implements Runnable {
    public final byte a;
    public final df b;

    public ge(df dfVar, byte b) {
        this.a = b;
        this.b = dfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        df dfVar = this.b;
        switch (b) {
            case 0:
                dfVar.dismiss();
                return;
            case 1:
                if (!dfVar.isShowing()) {
                    try {
                        dfVar.show();
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 2:
                int i = df.n1;
                dfVar.c();
                return;
            case 3:
                try {
                    dfVar.dismiss();
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 4:
                dfVar.dismiss();
                return;
            case 5:
                dfVar.dismiss();
                return;
            case 6:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                try {
                    dfVar.dismiss();
                    return;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    return;
                }
            default:
                dfVar.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    q51 Q = x51.b0(T).Q(2131624012, 36, qo6.M0(2131748191, null));
                    Q.u = true;
                    Q.j();
                    return;
                }
                return;
        }
    }
}
