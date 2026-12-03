package defpackage;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
public final class b8a implements pic {
    public final byte a;
    public final d8a b;
    public final boolean c;

    public b8a(d8a d8aVar, boolean z, byte b) {
        this.a = b;
        this.b = d8aVar;
        this.c = z;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        d8a d8aVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = d8aVar.X1;
                if (z) {
                    d8aVar.Y1.addAll(list);
                }
                if (d8aVar.i2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    d8aVar.d1(true, true);
                    d8aVar.Z0(true);
                    return;
                }
                return;
            default:
                d8aVar.U0(z, (Pair) obj);
                return;
        }
    }
}
