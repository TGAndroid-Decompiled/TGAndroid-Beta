package defpackage;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
public final class c8a implements qic {
    public final byte a;
    public final e8a b;
    public final boolean c;

    public c8a(e8a e8aVar, boolean z, byte b) {
        this.a = b;
        this.b = e8aVar;
        this.c = z;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        e8a e8aVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = e8aVar.X1;
                if (z) {
                    e8aVar.Y1.addAll(list);
                }
                if (e8aVar.i2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    e8aVar.d1(true, true);
                    e8aVar.Z0(true);
                    return;
                }
                return;
            default:
                e8aVar.U0(z, (Pair) obj);
                return;
        }
    }
}
