package defpackage;

import java.util.ArrayList;
public final class gba implements Runnable {
    public final byte a;
    public final iba b;

    public gba(iba ibaVar, byte b) {
        this.a = b;
        this.b = ibaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iba ibaVar = this.b;
        switch (b) {
            case 0:
                ibaVar.o = false;
                ibaVar.l = false;
                return;
            case 1:
                ibaVar.o = false;
                return;
            case 2:
                ibaVar.k();
                return;
            case 3:
                ibaVar.g(false);
                return;
            default:
                if (!ibaVar.o) {
                    ibaVar.o = true;
                    ArrayList arrayList = new ArrayList(ibaVar.j);
                    at7 b0 = at7.b0(ibaVar.a);
                    b0.a.b(new zc9(ibaVar, b0, arrayList, (byte) 19));
                    return;
                }
                return;
        }
    }
}
