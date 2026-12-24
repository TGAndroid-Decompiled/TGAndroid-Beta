package defpackage;

import java.util.ArrayList;
public final class ri4 implements Runnable {
    public final byte a;
    public final xg b;

    public ri4(xg xgVar, byte b) {
        this.a = b;
        this.b = xgVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xg xgVar = this.b;
        switch (b) {
            case 0:
                ((zi4) xgVar.c).a(xgVar.b, -4, (ArrayList) xgVar.d);
                return;
            case 1:
                ((zi4) xgVar.c).a(xgVar.b, -3, (ArrayList) xgVar.d);
                return;
            default:
                ((zi4) xgVar.c).a(xgVar.b, -4, (ArrayList) xgVar.d);
                return;
        }
    }
}
