package defpackage;

import java.util.ArrayList;
public final class hr3 implements Runnable {
    public final byte a;
    public final gfc b;
    public final ArrayList c;

    public hr3(gfc gfcVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = gfcVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        gfc gfcVar = this.b;
        switch (b) {
            case 0:
                gfcVar.a(arrayList);
                return;
            default:
                if (gfcVar != null) {
                    gfcVar.a(arrayList);
                    return;
                }
                return;
        }
    }
}
