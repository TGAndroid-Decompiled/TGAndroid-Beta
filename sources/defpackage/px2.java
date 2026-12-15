package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class px2 implements Runnable {
    public final byte a;
    public final by2 b;
    public final HashMap c;
    public final ArrayList d;
    public final HashMap e;

    public px2(by2 by2Var, ArrayList arrayList, HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 4;
        this.b = by2Var;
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
        by2 by2Var = this.b;
        switch (b) {
            case 0:
                by2Var.E(hashMap2, arrayList, hashMap, true);
                by2Var.N();
                by2Var.getNotificationCenter().k(25, new Object[0]);
                by2Var.getNotificationCenter().k(26, new Object[0]);
                return;
            case 1:
                by2Var.E(hashMap2, arrayList, hashMap, true);
                by2Var.N();
                by2Var.getNotificationCenter().k(25, new Object[0]);
                by2Var.getNotificationCenter().k(26, new Object[0]);
                return;
            case 2:
                by2Var.E(hashMap2, arrayList, hashMap, true);
                return;
            case 3:
                by2Var.E(hashMap2, arrayList, hashMap, true);
                by2Var.getNotificationCenter().k(26, new Object[0]);
                return;
            default:
                by2Var.d0 = arrayList;
                by2Var.e0 = hashMap2;
                by2Var.c0 = hashMap;
                return;
        }
    }

    public px2(by2 by2Var, HashMap hashMap, ArrayList arrayList, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = by2Var;
        this.c = hashMap;
        this.d = arrayList;
        this.e = hashMap2;
    }
}
