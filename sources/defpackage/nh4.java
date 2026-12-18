package defpackage;

import java.util.ArrayList;
public final class nh4 implements Runnable {
    public final byte a;
    public final xf b;

    public nh4(xf xfVar, byte b) {
        this.a = b;
        this.b = xfVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xf xfVar = this.b;
        switch (b) {
            case 0:
                ((vh4) xfVar.c).a(xfVar.b, -4, (ArrayList) xfVar.d);
                return;
            case 1:
                ((vh4) xfVar.c).a(xfVar.b, -3, (ArrayList) xfVar.d);
                return;
            default:
                ((vh4) xfVar.c).a(xfVar.b, -4, (ArrayList) xfVar.d);
                return;
        }
    }
}
