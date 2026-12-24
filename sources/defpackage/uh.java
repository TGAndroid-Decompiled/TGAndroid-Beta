package defpackage;

import java.util.HashMap;
public final class uh implements Runnable {
    public final byte a;
    public final kyc b;
    public final HashMap c;

    public uh(kyc kycVar, HashMap hashMap, byte b) {
        this.a = b;
        this.b = kycVar;
        this.c = hashMap;
    }

    @Override
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.c;
        kyc kycVar = this.b;
        switch (b) {
            case 0:
                kycVar.a(hashMap);
                return;
            default:
                kycVar.a(hashMap);
                return;
        }
    }
}
