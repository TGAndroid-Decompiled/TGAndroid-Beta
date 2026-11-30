package defpackage;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
public final class j6a implements ngc {
    public final byte a;
    public final l6a b;
    public final boolean c;

    public j6a(l6a l6aVar, boolean z, byte b) {
        this.a = b;
        this.b = l6aVar;
        this.c = z;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        l6a l6aVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = l6aVar.b2;
                if (z) {
                    l6aVar.c2.addAll(list);
                }
                if (l6aVar.m2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    l6aVar.j1(true, true);
                    l6aVar.f1(true);
                    return;
                }
                return;
            default:
                l6aVar.a1(z, (Pair) obj);
                return;
        }
    }
}
