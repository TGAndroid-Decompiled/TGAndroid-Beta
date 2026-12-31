package defpackage;

import java.util.ArrayList;
public final class rc4 implements Runnable {
    public final byte a;
    public final ug b;

    public rc4(ug ugVar, byte b) {
        this.a = b;
        this.b = ugVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ug ugVar = this.b;
        switch (b) {
            case 0:
                ((yc4) ugVar.c).a(ugVar.b, -4, (ArrayList) ugVar.d);
                return;
            case 1:
                ((yc4) ugVar.c).a(ugVar.b, -3, (ArrayList) ugVar.d);
                return;
            default:
                ((yc4) ugVar.c).a(ugVar.b, -4, (ArrayList) ugVar.d);
                return;
        }
    }
}
