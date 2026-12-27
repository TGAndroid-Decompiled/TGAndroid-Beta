package defpackage;

import java.util.ArrayList;
public final class ki4 implements Runnable {
    public final byte a;
    public final wg b;

    public ki4(wg wgVar, byte b) {
        this.a = b;
        this.b = wgVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wg wgVar = this.b;
        switch (b) {
            case 0:
                ((si4) wgVar.c).a(wgVar.b, -4, (ArrayList) wgVar.d);
                return;
            case 1:
                ((si4) wgVar.c).a(wgVar.b, -3, (ArrayList) wgVar.d);
                return;
            default:
                ((si4) wgVar.c).a(wgVar.b, -4, (ArrayList) wgVar.d);
                return;
        }
    }
}
