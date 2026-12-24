package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class f17 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final ef c;

    public f17(ef efVar, boolean[] zArr, byte b) {
        this.a = b;
        this.c = efVar;
        this.b = zArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ef efVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                if (!zArr[0]) {
                    efVar.show();
                    return;
                }
                return;
            case 1:
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                if (!zArr[0]) {
                    efVar.show();
                    return;
                }
                return;
            case 2:
                ConcurrentHashMap concurrentHashMap3 = MediaController.N1;
                try {
                    if (efVar.isShowing()) {
                        efVar.dismiss();
                    } else {
                        zArr[0] = true;
                    }
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 3:
                ConcurrentHashMap concurrentHashMap4 = MediaController.N1;
                try {
                    if (efVar.isShowing()) {
                        efVar.dismiss();
                    } else {
                        zArr[0] = true;
                    }
                    return;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return;
                }
            default:
                ConcurrentHashMap concurrentHashMap5 = MediaController.N1;
                if (!zArr[0]) {
                    efVar.show();
                    return;
                }
                return;
        }
    }

    public f17(boolean[] zArr, ef efVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = efVar;
    }
}
