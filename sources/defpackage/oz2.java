package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class oz2 implements Runnable {
    public final byte a;
    public final b03 b;
    public final HashMap c;
    public final ArrayList d;
    public final HashMap e;

    public oz2(b03 b03Var, ArrayList arrayList, HashMap hashMap, HashMap hashMap2) {
        this.a = (byte) 4;
        this.b = b03Var;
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
        b03 b03Var = this.b;
        switch (b) {
            case 0:
                b03Var.E(hashMap2, arrayList, hashMap, true);
                b03Var.N();
                b03Var.getNotificationCenter().k(25, new Object[0]);
                b03Var.getNotificationCenter().k(26, new Object[0]);
                return;
            case 1:
                b03Var.E(hashMap2, arrayList, hashMap, true);
                b03Var.N();
                b03Var.getNotificationCenter().k(25, new Object[0]);
                b03Var.getNotificationCenter().k(26, new Object[0]);
                return;
            case 2:
                b03Var.E(hashMap2, arrayList, hashMap, true);
                return;
            case 3:
                b03Var.E(hashMap2, arrayList, hashMap, true);
                b03Var.getNotificationCenter().k(26, new Object[0]);
                return;
            default:
                b03Var.g0 = arrayList;
                b03Var.h0 = hashMap2;
                b03Var.f0 = hashMap;
                return;
        }
    }

    public oz2(b03 b03Var, HashMap hashMap, ArrayList arrayList, HashMap hashMap2, byte b) {
        this.a = b;
        this.b = b03Var;
        this.c = hashMap;
        this.d = arrayList;
        this.e = hashMap2;
    }
}
