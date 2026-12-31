package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class jr6 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final bf c;

    public jr6(bf bfVar, boolean[] zArr, byte b) {
        this.a = b;
        this.c = bfVar;
        this.b = zArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        bf bfVar = this.c;
        boolean[] zArr = this.b;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                if (!zArr[0]) {
                    bfVar.show();
                    return;
                }
                return;
            case 1:
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                if (!zArr[0]) {
                    bfVar.show();
                    return;
                }
                return;
            case 2:
                ConcurrentHashMap concurrentHashMap3 = MediaController.N1;
                try {
                    if (bfVar.isShowing()) {
                        bfVar.dismiss();
                    } else {
                        zArr[0] = true;
                    }
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 3:
                ConcurrentHashMap concurrentHashMap4 = MediaController.N1;
                try {
                    if (bfVar.isShowing()) {
                        bfVar.dismiss();
                    } else {
                        zArr[0] = true;
                    }
                    return;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
            default:
                ConcurrentHashMap concurrentHashMap5 = MediaController.N1;
                if (!zArr[0]) {
                    bfVar.show();
                    return;
                }
                return;
        }
    }

    public jr6(boolean[] zArr, bf bfVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = bfVar;
    }
}
