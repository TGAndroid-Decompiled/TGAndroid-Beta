package defpackage;

import java.util.ArrayList;
public final class fs3 implements Runnable {
    public final byte a;
    public final shc b;
    public final ArrayList c;

    public fs3(shc shcVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = shcVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        shc shcVar = this.b;
        switch (b) {
            case 0:
                shcVar.a(arrayList);
                return;
            default:
                if (shcVar != null) {
                    shcVar.a(arrayList);
                    return;
                }
                return;
        }
    }
}
