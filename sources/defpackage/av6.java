package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class av6 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final de c;

    public av6(de deVar, boolean[] zArr, byte b) {
        this.a = b;
        this.c = deVar;
        this.b = zArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean[] zArr = this.b;
        de deVar = this.c;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                if (!zArr[0]) {
                    deVar.show();
                    return;
                }
                return;
            case 1:
                ConcurrentHashMap concurrentHashMap2 = MediaController.K1;
                if (!zArr[0]) {
                    deVar.show();
                    return;
                }
                return;
            case 2:
                ConcurrentHashMap concurrentHashMap3 = MediaController.K1;
                try {
                    if (deVar.isShowing()) {
                        deVar.dismiss();
                    } else {
                        zArr[0] = true;
                    }
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            default:
                ConcurrentHashMap concurrentHashMap4 = MediaController.K1;
                try {
                    if (deVar.isShowing()) {
                        deVar.dismiss();
                    } else {
                        zArr[0] = true;
                    }
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
        }
    }

    public av6(boolean[] zArr, de deVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = deVar;
    }
}
