package defpackage;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
public final class qba implements zmc {
    public final byte a;
    public final sba b;
    public final boolean c;

    public qba(sba sbaVar, boolean z, byte b) {
        this.a = b;
        this.b = sbaVar;
        this.c = z;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        sba sbaVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = sbaVar.X1;
                if (z) {
                    sbaVar.Y1.addAll(list);
                }
                if (sbaVar.i2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    sbaVar.d1(true, true);
                    sbaVar.Z0(true);
                    return;
                }
                return;
            default:
                sbaVar.U0(z, (Pair) obj);
                return;
        }
    }
}
