package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class uz2 implements Runnable {
    public final byte a;
    public final h03 b;
    public final HashMap c;
    public final ArrayList d;
    public final HashMap e;

    public uz2(h03 h03Var, ArrayList arrayList, HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 4;
        this.b = h03Var;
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
        h03 h03Var = this.b;
        switch (b) {
            case 0:
                h03Var.E(hashMap2, arrayList, hashMap, true);
                h03Var.N();
                h03Var.getNotificationCenter().k(25, new Object[0]);
                h03Var.getNotificationCenter().k(26, new Object[0]);
                return;
            case 1:
                h03Var.E(hashMap2, arrayList, hashMap, true);
                h03Var.N();
                h03Var.getNotificationCenter().k(25, new Object[0]);
                h03Var.getNotificationCenter().k(26, new Object[0]);
                return;
            case 2:
                h03Var.E(hashMap2, arrayList, hashMap, true);
                return;
            case 3:
                h03Var.E(hashMap2, arrayList, hashMap, true);
                h03Var.getNotificationCenter().k(26, new Object[0]);
                return;
            default:
                h03Var.g0 = arrayList;
                h03Var.h0 = hashMap2;
                h03Var.f0 = hashMap;
                return;
        }
    }

    public uz2(h03 h03Var, HashMap hashMap, ArrayList arrayList, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = h03Var;
        this.c = hashMap;
        this.d = arrayList;
        this.e = hashMap2;
    }
}
