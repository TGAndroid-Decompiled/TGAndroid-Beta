package defpackage;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
public final class nca implements ubf {
    public final byte a;
    public final qca b;
    public final boolean c;

    public nca(qca qcaVar, boolean z, byte b) {
        this.a = b;
        this.b = qcaVar;
        this.c = z;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        qca qcaVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = qcaVar.a2;
                if (z) {
                    qcaVar.b2.addAll(list);
                }
                if (qcaVar.l2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    qcaVar.e1(true, true);
                    qcaVar.a1(true);
                    return;
                }
                return;
            default:
                qcaVar.V0(z, (Pair) obj);
                return;
        }
    }
}
