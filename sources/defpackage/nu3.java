package defpackage;

import java.util.ArrayList;
public final class nu3 implements Runnable {
    public final byte a;
    public final ubf b;
    public final ArrayList c;

    public nu3(ubf ubfVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ubfVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        ubf ubfVar = this.b;
        switch (b) {
            case 0:
                ubfVar.a(arrayList);
                return;
            default:
                if (ubfVar != null) {
                    ubfVar.a(arrayList);
                    return;
                }
                return;
        }
    }
}
