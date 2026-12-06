package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ed implements Runnable {
    public final byte a;
    public final wd b;

    public ed(wd wdVar, byte b) {
        this.a = b;
        this.b = wdVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wd wdVar = this.b;
        switch (b) {
            case 0:
                wdVar.dismiss();
                return;
            case 1:
                wdVar.e();
                return;
            case 2:
                if (wdVar.p1) {
                    wdVar.p1 = false;
                    ul.r(wdVar.q1);
                    wdVar.a(wdVar.i1);
                    return;
                }
                return;
            case 3:
                wdVar.n1 = true;
                if (wdVar.l1 && wdVar.m1) {
                    wdVar.e();
                    return;
                }
                return;
            case 4:
                if (!wdVar.isShowing()) {
                    try {
                        wdVar.show();
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                return;
            case 5:
                try {
                    wdVar.dismiss();
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 6:
                wdVar.dismiss();
                return;
            case 7:
                wdVar.dismiss();
                return;
            case 8:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                try {
                    wdVar.dismiss();
                    return;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    return;
                }
            default:
                wdVar.dismiss();
                e S = LaunchActivity.S();
                if (S != null) {
                    z31 Q = h41.b0(S).Q(2131624012, 36, fg6.M0(2131748296, null));
                    Q.u = true;
                    Q.j();
                    return;
                }
                return;
        }
    }
}
