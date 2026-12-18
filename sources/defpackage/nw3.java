package defpackage;

import java.util.ArrayList;
public final class nw3 implements Runnable {
    public final byte a;
    public final yvc b;
    public final ArrayList c;

    public nw3(yvc yvcVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = yvcVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        yvc yvcVar = this.b;
        switch (b) {
            case 0:
                yvcVar.a(arrayList);
                return;
            default:
                if (yvcVar != null) {
                    yvcVar.a(arrayList);
                    return;
                }
                return;
        }
    }
}
