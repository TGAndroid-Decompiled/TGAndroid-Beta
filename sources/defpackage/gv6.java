package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class gv6 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final ze c;

    public gv6(ze zeVar, boolean[] zArr, byte b) {
        this.a = b;
        this.c = zeVar;
        this.b = zArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ze zeVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                if (!zArr[0]) {
                    zeVar.show();
                    return;
                }
                return;
            case 1:
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                if (!zArr[0]) {
                    zeVar.show();
                    return;
                }
                return;
            case 2:
                ConcurrentHashMap concurrentHashMap3 = MediaController.N1;
                try {
                    if (zeVar.isShowing()) {
                        zeVar.dismiss();
                    } else {
                        zArr[0] = true;
                    }
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 3:
                ConcurrentHashMap concurrentHashMap4 = MediaController.N1;
                try {
                    if (zeVar.isShowing()) {
                        zeVar.dismiss();
                    } else {
                        zArr[0] = true;
                    }
                    return;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
            default:
                ConcurrentHashMap concurrentHashMap5 = MediaController.N1;
                if (!zArr[0]) {
                    zeVar.show();
                    return;
                }
                return;
        }
    }

    public gv6(boolean[] zArr, ze zeVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = zeVar;
    }
}
