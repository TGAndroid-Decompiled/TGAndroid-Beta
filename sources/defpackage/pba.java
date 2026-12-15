package defpackage;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
public final class pba implements xmc {
    public final byte a;
    public final rba b;
    public final boolean c;

    public pba(rba rbaVar, boolean z, byte b) {
        this.a = b;
        this.b = rbaVar;
        this.c = z;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        rba rbaVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = rbaVar.X1;
                if (z) {
                    rbaVar.Y1.addAll(list);
                }
                if (rbaVar.i2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    rbaVar.d1(true, true);
                    rbaVar.Z0(true);
                    return;
                }
                return;
            default:
                rbaVar.U0(z, (Pair) obj);
                return;
        }
    }
}
