package defpackage;

import java.util.ArrayList;
public final class at3 implements Runnable {
    public final byte a;
    public final fkc b;
    public final ArrayList c;

    public at3(fkc fkcVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = fkcVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        fkc fkcVar = this.b;
        switch (b) {
            case 0:
                fkcVar.a(arrayList);
                return;
            default:
                if (fkcVar != null) {
                    fkcVar.a(arrayList);
                    return;
                }
                return;
        }
    }
}
