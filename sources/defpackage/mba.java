package defpackage;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
public final class mba implements qmc {
    public final byte a;
    public final oba b;
    public final boolean c;

    public mba(oba obaVar, boolean z, byte b) {
        this.a = b;
        this.b = obaVar;
        this.c = z;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        oba obaVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = obaVar.X1;
                if (z) {
                    obaVar.Y1.addAll(list);
                }
                if (obaVar.i2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    obaVar.d1(true, true);
                    obaVar.Z0(true);
                    return;
                }
                return;
            default:
                obaVar.U0(z, (Pair) obj);
                return;
        }
    }
}
