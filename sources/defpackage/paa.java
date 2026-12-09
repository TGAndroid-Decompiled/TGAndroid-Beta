package defpackage;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
public final class paa implements glc {
    public final byte a;
    public final raa b;
    public final boolean c;

    public paa(raa raaVar, boolean z, byte b) {
        this.a = b;
        this.b = raaVar;
        this.c = z;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        raa raaVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = raaVar.X1;
                if (z) {
                    raaVar.Y1.addAll(list);
                }
                if (raaVar.i2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    raaVar.d1(true, true);
                    raaVar.Z0(true);
                    return;
                }
                return;
            default:
                raaVar.U0(z, (Pair) obj);
                return;
        }
    }
}
