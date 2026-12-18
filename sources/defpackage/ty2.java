package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class ty2 implements Runnable {
    public final byte a;
    public final gz2 b;
    public final HashMap c;
    public final ArrayList d;
    public final HashMap e;

    public ty2(gz2 gz2Var, ArrayList arrayList, HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 4;
        this.b = gz2Var;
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
        gz2 gz2Var = this.b;
        switch (b) {
            case 0:
                gz2Var.E(hashMap2, arrayList, hashMap, true);
                gz2Var.N();
                gz2Var.getNotificationCenter().k(25, new Object[0]);
                gz2Var.getNotificationCenter().k(26, new Object[0]);
                return;
            case 1:
                gz2Var.E(hashMap2, arrayList, hashMap, true);
                gz2Var.N();
                gz2Var.getNotificationCenter().k(25, new Object[0]);
                gz2Var.getNotificationCenter().k(26, new Object[0]);
                return;
            case 2:
                gz2Var.E(hashMap2, arrayList, hashMap, true);
                return;
            case 3:
                gz2Var.E(hashMap2, arrayList, hashMap, true);
                gz2Var.getNotificationCenter().k(26, new Object[0]);
                return;
            default:
                gz2Var.g0 = arrayList;
                gz2Var.h0 = hashMap2;
                gz2Var.f0 = hashMap;
                return;
        }
    }

    public ty2(gz2 gz2Var, HashMap hashMap, ArrayList arrayList, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = gz2Var;
        this.c = hashMap;
        this.d = arrayList;
        this.e = hashMap2;
    }
}
