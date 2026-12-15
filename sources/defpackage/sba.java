package defpackage;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
public final class sba implements cnc {
    public final byte a;
    public final uba b;
    public final boolean c;

    public sba(uba ubaVar, boolean z, byte b) {
        this.a = b;
        this.b = ubaVar;
        this.c = z;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        uba ubaVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = ubaVar.X1;
                if (z) {
                    ubaVar.Y1.addAll(list);
                }
                if (ubaVar.i2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    ubaVar.d1(true, true);
                    ubaVar.Z0(true);
                    return;
                }
                return;
            default:
                ubaVar.U0(z, (Pair) obj);
                return;
        }
    }
}
