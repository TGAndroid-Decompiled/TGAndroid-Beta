package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class mx2 implements Runnable {
    public final byte a;
    public final yx2 b;
    public final HashMap c;
    public final ArrayList d;
    public final HashMap e;

    public mx2(yx2 yx2Var, ArrayList arrayList, HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 4;
        this.b = yx2Var;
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
        yx2 yx2Var = this.b;
        switch (b) {
            case 0:
                yx2Var.E(hashMap2, arrayList, hashMap, true);
                yx2Var.N();
                yx2Var.getNotificationCenter().k(25, new Object[0]);
                yx2Var.getNotificationCenter().k(26, new Object[0]);
                return;
            case 1:
                yx2Var.E(hashMap2, arrayList, hashMap, true);
                yx2Var.N();
                yx2Var.getNotificationCenter().k(25, new Object[0]);
                yx2Var.getNotificationCenter().k(26, new Object[0]);
                return;
            case 2:
                yx2Var.E(hashMap2, arrayList, hashMap, true);
                return;
            case 3:
                yx2Var.E(hashMap2, arrayList, hashMap, true);
                yx2Var.getNotificationCenter().k(26, new Object[0]);
                return;
            default:
                yx2Var.d0 = arrayList;
                yx2Var.e0 = hashMap2;
                yx2Var.c0 = hashMap;
                return;
        }
    }

    public mx2(yx2 yx2Var, HashMap hashMap, ArrayList arrayList, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = yx2Var;
        this.c = hashMap;
        this.d = arrayList;
        this.e = hashMap2;
    }
}
