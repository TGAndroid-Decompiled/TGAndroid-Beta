package defpackage;

import java.util.ArrayList;
public final class gt3 implements Runnable {
    public final byte a;
    public final xkc b;
    public final ArrayList c;

    public gt3(xkc xkcVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = xkcVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        xkc xkcVar = this.b;
        switch (b) {
            case 0:
                xkcVar.a(arrayList);
                return;
            default:
                if (xkcVar != null) {
                    xkcVar.a(arrayList);
                    return;
                }
                return;
        }
    }
}
