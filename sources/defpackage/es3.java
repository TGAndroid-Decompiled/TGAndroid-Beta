package defpackage;

import java.util.ArrayList;
public final class es3 implements Runnable {
    public final byte a;
    public final phc b;
    public final ArrayList c;

    public es3(phc phcVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = phcVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        phc phcVar = this.b;
        switch (b) {
            case 0:
                phcVar.a(arrayList);
                return;
            default:
                if (phcVar != null) {
                    phcVar.a(arrayList);
                    return;
                }
                return;
        }
    }
}
