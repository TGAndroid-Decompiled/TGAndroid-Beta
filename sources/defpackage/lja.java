package defpackage;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
public final class lja implements yvc {
    public final byte a;
    public final nja b;
    public final boolean c;

    public lja(nja njaVar, boolean z, byte b) {
        this.a = b;
        this.b = njaVar;
        this.c = z;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        nja njaVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = njaVar.a2;
                if (z) {
                    njaVar.b2.addAll(list);
                }
                if (njaVar.l2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    njaVar.d1(true, true);
                    njaVar.Z0(true);
                    return;
                }
                return;
            default:
                njaVar.U0(z, (Pair) obj);
                return;
        }
    }
}
