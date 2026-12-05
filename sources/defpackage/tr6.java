package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import org.telegram.messenger.MediaController;
public final class tr6 implements Runnable {
    public final byte a;
    public final boolean[] b;
    public final qd c;

    public tr6(qd qdVar, boolean[] zArr, byte b) {
        this.a = b;
        this.c = qdVar;
        this.b = zArr;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean[] zArr = this.b;
        qd qdVar = this.c;
        switch (b) {
            case 0:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (!zArr[0]) {
                    qdVar.show();
                    return;
                }
                return;
            case 1:
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                if (!zArr[0]) {
                    qdVar.show();
                    return;
                }
                return;
            case 2:
                ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                try {
                    if (qdVar.isShowing()) {
                        qdVar.dismiss();
                    } else {
                        zArr[0] = true;
                    }
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            default:
                ConcurrentHashMap concurrentHashMap4 = MediaController.W1;
                try {
                    if (qdVar.isShowing()) {
                        qdVar.dismiss();
                    } else {
                        zArr[0] = true;
                    }
                    return;
                } catch (Exception e2) {
                    ef4.g(e2, true);
                    return;
                }
        }
    }

    public tr6(boolean[] zArr, qd qdVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = qdVar;
    }
}
