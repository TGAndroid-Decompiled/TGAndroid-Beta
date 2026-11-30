package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class iv2 implements Runnable {
    public final byte a;
    public final wv2 b;
    public final HashMap c;
    public final ArrayList d;
    public final HashMap e;

    public iv2(wv2 wv2Var, ArrayList arrayList, HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 4;
        this.b = wv2Var;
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
        wv2 wv2Var = this.b;
        switch (b) {
            case 0:
                wv2Var.E(hashMap2, arrayList, hashMap, true);
                wv2Var.N();
                wv2Var.getNotificationCenter().k(25, new Object[0]);
                wv2Var.getNotificationCenter().k(26, new Object[0]);
                return;
            case 1:
                wv2Var.E(hashMap2, arrayList, hashMap, true);
                wv2Var.N();
                wv2Var.getNotificationCenter().k(25, new Object[0]);
                wv2Var.getNotificationCenter().k(26, new Object[0]);
                return;
            case 2:
                wv2Var.E(hashMap2, arrayList, hashMap, true);
                return;
            case 3:
                wv2Var.E(hashMap2, arrayList, hashMap, true);
                wv2Var.getNotificationCenter().k(26, new Object[0]);
                return;
            default:
                wv2Var.d0 = arrayList;
                wv2Var.e0 = hashMap2;
                wv2Var.c0 = hashMap;
                return;
        }
    }

    public iv2(wv2 wv2Var, HashMap hashMap, ArrayList arrayList, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = wv2Var;
        this.c = hashMap;
        this.d = arrayList;
        this.e = hashMap2;
    }
}
