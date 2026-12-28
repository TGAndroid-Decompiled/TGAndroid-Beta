package defpackage;

import java.util.ArrayList;
public final class re4 implements Runnable {
    public final byte a;
    public final tg b;

    public re4(tg tgVar, byte b) {
        this.a = b;
        this.b = tgVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tg tgVar = this.b;
        switch (b) {
            case 0:
                ((af4) tgVar.c).a(tgVar.b, -4, (ArrayList) tgVar.d);
                return;
            case 1:
                ((af4) tgVar.c).a(tgVar.b, -3, (ArrayList) tgVar.d);
                return;
            default:
                ((af4) tgVar.c).a(tgVar.b, -4, (ArrayList) tgVar.d);
                return;
        }
    }
}
