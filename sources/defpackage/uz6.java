package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class uz6 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final ee c;

    public uz6(ee eeVar, boolean[] zArr, byte b) {
        this.a = b;
        this.c = eeVar;
        this.b = zArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ee eeVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                if (!zArr[0]) {
                    eeVar.show();
                    return;
                }
                return;
            case 1:
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                if (!zArr[0]) {
                    eeVar.show();
                    return;
                }
                return;
            case 2:
                ConcurrentHashMap concurrentHashMap3 = MediaController.N1;
                try {
                    if (eeVar.isShowing()) {
                        eeVar.dismiss();
                    } else {
                        zArr[0] = true;
                    }
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 3:
                ConcurrentHashMap concurrentHashMap4 = MediaController.N1;
                try {
                    if (eeVar.isShowing()) {
                        eeVar.dismiss();
                    } else {
                        zArr[0] = true;
                    }
                    return;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
            default:
                ConcurrentHashMap concurrentHashMap5 = MediaController.N1;
                if (!zArr[0]) {
                    eeVar.show();
                    return;
                }
                return;
        }
    }

    public uz6(boolean[] zArr, ee eeVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = eeVar;
    }
}
