package defpackage;

import java.util.ArrayList;
public final class eb4 implements Runnable {
    public final byte a;
    public final cg b;

    public eb4(cg cgVar, byte b) {
        this.a = b;
        this.b = cgVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cg cgVar = this.b;
        switch (b) {
            case 0:
                ((mb4) cgVar.c).a(cgVar.b, -4, (ArrayList) cgVar.d);
                return;
            case 1:
                ((mb4) cgVar.c).a(cgVar.b, -3, (ArrayList) cgVar.d);
                return;
            default:
                ((mb4) cgVar.c).a(cgVar.b, -4, (ArrayList) cgVar.d);
                return;
        }
    }
}
