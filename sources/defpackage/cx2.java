package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class cx2 implements Runnable {
    public final byte a;
    public final px2 b;
    public final HashMap c;
    public final ArrayList d;
    public final HashMap e;

    public cx2(px2 px2Var, ArrayList arrayList, HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 4;
        this.b = px2Var;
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
        px2 px2Var = this.b;
        switch (b) {
            case 0:
                px2Var.E(hashMap2, arrayList, hashMap, true);
                px2Var.N();
                px2Var.getNotificationCenter().k(25, new Object[0]);
                px2Var.getNotificationCenter().k(26, new Object[0]);
                return;
            case 1:
                px2Var.E(hashMap2, arrayList, hashMap, true);
                px2Var.N();
                px2Var.getNotificationCenter().k(25, new Object[0]);
                px2Var.getNotificationCenter().k(26, new Object[0]);
                return;
            case 2:
                px2Var.E(hashMap2, arrayList, hashMap, true);
                return;
            case 3:
                px2Var.E(hashMap2, arrayList, hashMap, true);
                px2Var.getNotificationCenter().k(26, new Object[0]);
                return;
            default:
                px2Var.d0 = arrayList;
                px2Var.e0 = hashMap2;
                px2Var.c0 = hashMap;
                return;
        }
    }

    public cx2(px2 px2Var, HashMap hashMap, ArrayList arrayList, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = px2Var;
        this.c = hashMap;
        this.d = arrayList;
        this.e = hashMap2;
    }
}
