package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class ex2 implements Runnable {
    public final byte a;
    public final sx2 b;
    public final HashMap c;
    public final ArrayList d;
    public final HashMap e;

    public ex2(sx2 sx2Var, ArrayList arrayList, HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 4;
        this.b = sx2Var;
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
        sx2 sx2Var = this.b;
        switch (b) {
            case 0:
                sx2Var.E(hashMap2, arrayList, hashMap, true);
                sx2Var.N();
                sx2Var.getNotificationCenter().k(25, new Object[0]);
                sx2Var.getNotificationCenter().k(26, new Object[0]);
                return;
            case 1:
                sx2Var.E(hashMap2, arrayList, hashMap, true);
                sx2Var.N();
                sx2Var.getNotificationCenter().k(25, new Object[0]);
                sx2Var.getNotificationCenter().k(26, new Object[0]);
                return;
            case 2:
                sx2Var.E(hashMap2, arrayList, hashMap, true);
                return;
            case 3:
                sx2Var.E(hashMap2, arrayList, hashMap, true);
                sx2Var.getNotificationCenter().k(26, new Object[0]);
                return;
            default:
                sx2Var.d0 = arrayList;
                sx2Var.e0 = hashMap2;
                sx2Var.c0 = hashMap;
                return;
        }
    }

    public ex2(sx2 sx2Var, HashMap hashMap, ArrayList arrayList, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = sx2Var;
        this.c = hashMap;
        this.d = arrayList;
        this.e = hashMap2;
    }
}
