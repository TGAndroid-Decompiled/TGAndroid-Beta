package defpackage;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
public final class j5a implements rfc {
    public final byte a;
    public final l5a b;
    public final boolean c;

    public j5a(l5a l5aVar, boolean z, byte b) {
        this.a = b;
        this.b = l5aVar;
        this.c = z;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        l5a l5aVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = l5aVar.b2;
                if (z) {
                    l5aVar.c2.addAll(list);
                }
                if (l5aVar.m2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    l5aVar.j1(true, true);
                    l5aVar.f1(true);
                    return;
                }
                return;
            default:
                l5aVar.a1(z, (Pair) obj);
                return;
        }
    }
}
