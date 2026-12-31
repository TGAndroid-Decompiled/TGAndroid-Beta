package defpackage;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
public final class n6a implements yjf {
    public final byte a;
    public final q6a b;
    public final boolean c;

    public n6a(q6a q6aVar, boolean z, byte b) {
        this.a = b;
        this.b = q6aVar;
        this.c = z;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        q6a q6aVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = q6aVar.a2;
                if (z) {
                    q6aVar.b2.addAll(list);
                }
                if (q6aVar.l2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    q6aVar.e1(true, true);
                    q6aVar.a1(true);
                    return;
                }
                return;
            default:
                q6aVar.V0(z, (Pair) obj);
                return;
        }
    }
}
