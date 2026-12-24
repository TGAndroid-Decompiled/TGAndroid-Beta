package defpackage;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
public final class ela implements kyc {
    public final byte a;
    public final gla b;
    public final boolean c;

    public ela(gla glaVar, boolean z, byte b) {
        this.a = b;
        this.b = glaVar;
        this.c = z;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        gla glaVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = glaVar.a2;
                if (z) {
                    glaVar.b2.addAll(list);
                }
                if (glaVar.l2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    glaVar.e1(true, true);
                    glaVar.a1(true);
                    return;
                }
                return;
            default:
                glaVar.V0(z, (Pair) obj);
                return;
        }
    }
}
