package defpackage;

import java.util.ArrayList;
public final class sx3 implements Runnable {
    public final byte a;
    public final cxc b;
    public final ArrayList c;

    public sx3(cxc cxcVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = cxcVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        cxc cxcVar = this.b;
        switch (b) {
            case 0:
                cxcVar.a(arrayList);
                return;
            default:
                if (cxcVar != null) {
                    cxcVar.a(arrayList);
                    return;
                }
                return;
        }
    }
}
