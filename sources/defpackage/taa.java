package defpackage;

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
public final class taa implements d8f {
    public final byte a;
    public final waa b;
    public final boolean c;

    public taa(waa waaVar, boolean z, byte b) {
        this.a = b;
        this.b = waaVar;
        this.c = z;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        boolean z = this.c;
        waa waaVar = this.b;
        switch (b) {
            case 0:
                List list = (List) obj;
                ArrayList arrayList = waaVar.a2;
                if (z) {
                    waaVar.b2.addAll(list);
                }
                if (waaVar.l2 == 1) {
                    arrayList.clear();
                    arrayList.addAll(list);
                    waaVar.e1(true, true);
                    waaVar.a1(true);
                    return;
                }
                return;
            default:
                waaVar.V0(z, (Pair) obj);
                return;
        }
    }
}
