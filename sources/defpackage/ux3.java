package defpackage;

import java.util.ArrayList;
public final class ux3 implements Runnable {
    public final byte a;
    public final kyc b;
    public final ArrayList c;

    public ux3(kyc kycVar, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = kycVar;
        this.c = arrayList;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.c;
        kyc kycVar = this.b;
        switch (b) {
            case 0:
                kycVar.a(arrayList);
                return;
            default:
                if (kycVar != null) {
                    kycVar.a(arrayList);
                    return;
                }
                return;
        }
    }
}
