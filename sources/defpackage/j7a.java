package defpackage;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
public final class j7a implements phc {
    public final byte a;
    public final l7a b;
    public final boolean c;

    public j7a(l7a l7aVar, boolean z, byte b) {
        this.a = b;
        this.b = l7aVar;
        this.c = z;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        l7a l7aVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = l7aVar.X1;
                if (z) {
                    l7aVar.Y1.addAll(list);
                }
                if (l7aVar.i2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    l7aVar.d1(true, true);
                    l7aVar.Z0(true);
                    return;
                }
                return;
            default:
                l7aVar.U0(z, (Pair) obj);
                return;
        }
    }
}
