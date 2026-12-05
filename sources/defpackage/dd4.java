package defpackage;

import java.util.ArrayList;
public final class dd4 implements Runnable {
    public final byte a;
    public final kf b;

    public dd4(kf kfVar, byte b) {
        this.a = b;
        this.b = kfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kf kfVar = this.b;
        switch (b) {
            case 0:
                ((ld4) kfVar.c).a(kfVar.b, -4, (ArrayList) kfVar.d);
                return;
            case 1:
                ((ld4) kfVar.c).a(kfVar.b, -3, (ArrayList) kfVar.d);
                return;
            default:
                ((ld4) kfVar.c).a(kfVar.b, -4, (ArrayList) kfVar.d);
                return;
        }
    }
}
