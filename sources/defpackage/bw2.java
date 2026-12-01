package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class bw2 implements Runnable {
    public final byte a;
    public final pw2 b;
    public final HashMap c;
    public final ArrayList d;
    public final HashMap e;

    public bw2(pw2 pw2Var, ArrayList arrayList, HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 4;
        this.b = pw2Var;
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
        pw2 pw2Var = this.b;
        switch (b) {
            case 0:
                pw2Var.E(hashMap2, arrayList, hashMap, true);
                pw2Var.N();
                pw2Var.getNotificationCenter().k(25, new Object[0]);
                pw2Var.getNotificationCenter().k(26, new Object[0]);
                return;
            case 1:
                pw2Var.E(hashMap2, arrayList, hashMap, true);
                pw2Var.N();
                pw2Var.getNotificationCenter().k(25, new Object[0]);
                pw2Var.getNotificationCenter().k(26, new Object[0]);
                return;
            case 2:
                pw2Var.E(hashMap2, arrayList, hashMap, true);
                return;
            case 3:
                pw2Var.E(hashMap2, arrayList, hashMap, true);
                pw2Var.getNotificationCenter().k(26, new Object[0]);
                return;
            default:
                pw2Var.d0 = arrayList;
                pw2Var.e0 = hashMap2;
                pw2Var.c0 = hashMap;
                return;
        }
    }

    public bw2(pw2 pw2Var, HashMap hashMap, ArrayList arrayList, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = pw2Var;
        this.c = hashMap;
        this.d = arrayList;
        this.e = hashMap2;
    }
}
