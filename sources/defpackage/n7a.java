package defpackage;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
public final class n7a implements vhc {
    public final byte a;
    public final p7a b;
    public final boolean c;

    public n7a(p7a p7aVar, boolean z, byte b) {
        this.a = b;
        this.b = p7aVar;
        this.c = z;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        p7a p7aVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = p7aVar.X1;
                if (z) {
                    p7aVar.Y1.addAll(list);
                }
                if (p7aVar.i2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    p7aVar.d1(true, true);
                    p7aVar.Z0(true);
                    return;
                }
                return;
            default:
                p7aVar.U0(z, (Pair) obj);
                return;
        }
    }
}
