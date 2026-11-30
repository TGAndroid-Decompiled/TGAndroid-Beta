package defpackage;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
public final class c5a implements gfc {
    public final byte a;
    public final e5a b;
    public final boolean c;

    public c5a(e5a e5aVar, boolean z, byte b) {
        this.a = b;
        this.b = e5aVar;
        this.c = z;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        e5a e5aVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = e5aVar.b2;
                if (z) {
                    e5aVar.c2.addAll(list);
                }
                if (e5aVar.m2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    e5aVar.j1(true, true);
                    e5aVar.f1(true);
                    return;
                }
                return;
            default:
                e5aVar.a1(z, (Pair) obj);
                return;
        }
    }
}
