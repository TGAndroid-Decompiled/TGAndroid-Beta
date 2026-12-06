package defpackage;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
public final class u9a implements mkc {
    public final byte a;
    public final w9a b;
    public final boolean c;

    public u9a(w9a w9aVar, boolean z, byte b) {
        this.a = b;
        this.b = w9aVar;
        this.c = z;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        w9a w9aVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = w9aVar.X1;
                if (z) {
                    w9aVar.Y1.addAll(list);
                }
                if (w9aVar.i2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    w9aVar.d1(true, true);
                    w9aVar.Z0(true);
                    return;
                }
                return;
            default:
                w9aVar.U0(z, (Pair) obj);
                return;
        }
    }
}
