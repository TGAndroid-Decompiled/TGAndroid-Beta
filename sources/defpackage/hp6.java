package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class hp6 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final ie c;

    public hp6(ie ieVar, boolean[] zArr, byte b) {
        this.a = b;
        this.c = ieVar;
        this.b = zArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean[] zArr = this.b;
        ie ieVar = this.c;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (!zArr[0]) {
                    ieVar.show();
                    return;
                }
                return;
            case 1:
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                if (!zArr[0]) {
                    ieVar.show();
                    return;
                }
                return;
            case 2:
                ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                try {
                    if (ieVar.isShowing()) {
                        ieVar.dismiss();
                    } else {
                        zArr[0] = true;
                    }
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            default:
                ConcurrentHashMap concurrentHashMap4 = MediaController.W1;
                try {
                    if (ieVar.isShowing()) {
                        ieVar.dismiss();
                    } else {
                        zArr[0] = true;
                    }
                    return;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                    return;
                }
        }
    }

    public hp6(boolean[] zArr, ie ieVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = ieVar;
    }
}
