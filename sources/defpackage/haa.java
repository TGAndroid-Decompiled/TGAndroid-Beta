package defpackage;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
public final class haa implements xkc {
    public final byte a;
    public final jaa b;
    public final boolean c;

    public haa(jaa jaaVar, boolean z, byte b) {
        this.a = b;
        this.b = jaaVar;
        this.c = z;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        jaa jaaVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = jaaVar.X1;
                if (z) {
                    jaaVar.Y1.addAll(list);
                }
                if (jaaVar.i2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    jaaVar.d1(true, true);
                    jaaVar.Z0(true);
                    return;
                }
                return;
            default:
                jaaVar.U0(z, (Pair) obj);
                return;
        }
    }
}
