package defpackage;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
public final class j9a implements fkc {
    public final byte a;
    public final l9a b;
    public final boolean c;

    public j9a(l9a l9aVar, boolean z, byte b) {
        this.a = b;
        this.b = l9aVar;
        this.c = z;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        l9a l9aVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = l9aVar.X1;
                if (z) {
                    l9aVar.Y1.addAll(list);
                }
                if (l9aVar.i2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    l9aVar.d1(true, true);
                    l9aVar.Z0(true);
                    return;
                }
                return;
            default:
                l9aVar.U0(z, (Pair) obj);
                return;
        }
    }
}
