package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class ln {
    public ArrayList a;
    public HashMap b;
    public ArrayList c;

    public final void a() {
        ArrayList arrayList = this.a;
        for (int i = 0; i < arrayList.size(); i++) {
            ((kn) arrayList.get(i)).d.spanDrawn = false;
        }
    }

    public final void b(int i) {
        kn knVar = (kn) this.a.remove(i);
        HashMap hashMap = this.b;
        nn nnVar = (nn) hashMap.get(knVar.c);
        if (nnVar != null) {
            ArrayList arrayList = nnVar.b;
            arrayList.remove(knVar);
            if (arrayList.isEmpty()) {
                hashMap.remove(knVar.c);
                this.c.remove(nnVar);
            }
            en enVar = knVar.f;
            if (enVar != null) {
                enVar.n(knVar);
                return;
            }
            return;
        }
        tk4.h("!!!");
    }
}
