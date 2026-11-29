package defpackage;

import java.util.ArrayList;
public final class es3 implements Runnable {
    public final byte a;
    public final rfc b;
    public final ArrayList c;

    public es3(rfc rfcVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = rfcVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        rfc rfcVar = this.b;
        switch (b) {
            case 0:
                rfcVar.a(arrayList);
                return;
            default:
                if (rfcVar != null) {
                    rfcVar.a(arrayList);
                    return;
                }
                return;
        }
    }
}
