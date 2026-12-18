package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.CountDownLatch;
public final class lga implements Runnable {
    public final byte a;
    public final iia b;

    public lga(iia iiaVar, byte b) {
        this.a = b;
        this.b = iiaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iia iiaVar = this.b;
        switch (b) {
            case 0:
                iiaVar.getClass();
                HashSet hashSet = vt5.a;
                o03 o03Var = py5.z().p;
                if (((CountDownLatch) o03Var.c) == null) {
                    o03Var.c = new CountDownLatch(1);
                }
                vt5.b = true;
                vt5.e = false;
                vt5.g = false;
                cm.g3(new lga(iiaVar, (byte) 2), 0L);
                return;
            case 1:
                ArrayList arrayList = iiaVar.F1;
                if (arrayList != null) {
                    arrayList.clear();
                }
                ArrayList arrayList2 = iiaVar.G1;
                if (arrayList2 != null) {
                    arrayList2.clear();
                }
                ArrayList arrayList3 = iiaVar.I1;
                if (arrayList3 != null) {
                    arrayList3.clear();
                }
                iiaVar.u0.E(true);
                return;
            case 2:
                iiaVar.Z1.start();
                return;
            case 3:
                iiaVar.A(true, true, true);
                return;
            default:
                v18 e = v18.e();
                lga lgaVar = iiaVar.W1;
                e.e.remove(lgaVar);
                v18.e().d(lgaVar);
                return;
        }
    }
}
