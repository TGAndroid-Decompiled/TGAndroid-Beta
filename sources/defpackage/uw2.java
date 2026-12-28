package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class uw2 implements Runnable {
    public final byte a;
    public final hx2 b;
    public final HashMap c;
    public final ArrayList d;
    public final HashMap e;

    public uw2(hx2 hx2Var, ArrayList arrayList, HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 4;
        this.b = hx2Var;
        this.d = arrayList;
        this.c = hashMap;
        this.e = hashMap2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        HashMap hashMap = this.e;
        HashMap hashMap2 = this.c;
        ArrayList arrayList = this.d;
        hx2 hx2Var = this.b;
        switch (b) {
            case 0:
                hx2Var.E(hashMap2, arrayList, hashMap, true);
                hx2Var.N();
                hx2Var.getNotificationCenter().k(25, new Object[0]);
                hx2Var.getNotificationCenter().k(26, new Object[0]);
                return;
            case 1:
                hx2Var.E(hashMap2, arrayList, hashMap, true);
                hx2Var.N();
                hx2Var.getNotificationCenter().k(25, new Object[0]);
                hx2Var.getNotificationCenter().k(26, new Object[0]);
                return;
            case 2:
                hx2Var.E(hashMap2, arrayList, hashMap, true);
                return;
            case 3:
                hx2Var.E(hashMap2, arrayList, hashMap, true);
                hx2Var.getNotificationCenter().k(26, new Object[0]);
                return;
            default:
                hx2Var.g0 = arrayList;
                hx2Var.h0 = hashMap2;
                hx2Var.f0 = hashMap;
                return;
        }
    }

    public uw2(hx2 hx2Var, HashMap hashMap, ArrayList arrayList, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = hx2Var;
        this.c = hashMap;
        this.d = arrayList;
        this.e = hashMap2;
    }
}
