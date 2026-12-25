package defpackage;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
public final class dka implements cxc {
    public final byte a;
    public final fka b;
    public final boolean c;

    public dka(fka fkaVar, boolean z, byte b) {
        this.a = b;
        this.b = fkaVar;
        this.c = z;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        fka fkaVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = fkaVar.a2;
                if (z) {
                    fkaVar.b2.addAll(list);
                }
                if (fkaVar.l2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    fkaVar.e1(true, true);
                    fkaVar.a1(true);
                    return;
                }
                return;
            default:
                fkaVar.V0(z, (Pair) obj);
                return;
        }
    }
}
