package defpackage;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
public final class m7a implements shc {
    public final byte a;
    public final o7a b;
    public final boolean c;

    public m7a(o7a o7aVar, boolean z, byte b) {
        this.a = b;
        this.b = o7aVar;
        this.c = z;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        o7a o7aVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = o7aVar.X1;
                if (z) {
                    o7aVar.Y1.addAll(list);
                }
                if (o7aVar.i2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    o7aVar.d1(true, true);
                    o7aVar.Z0(true);
                    return;
                }
                return;
            default:
                o7aVar.U0(z, (Pair) obj);
                return;
        }
    }
}
