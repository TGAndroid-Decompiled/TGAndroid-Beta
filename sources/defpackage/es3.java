package defpackage;

import java.util.ArrayList;
public final class es3 implements Runnable {
    public final byte a;
    public final vhc b;
    public final ArrayList c;

    public es3(vhc vhcVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = vhcVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        vhc vhcVar = this.b;
        switch (b) {
            case 0:
                vhcVar.a(arrayList);
                return;
            default:
                if (vhcVar != null) {
                    vhcVar.a(arrayList);
                    return;
                }
                return;
        }
    }
}
