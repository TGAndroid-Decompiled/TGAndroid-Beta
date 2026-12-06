package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class qm {
    public ArrayList a;
    public HashMap b;
    public ArrayList c;

    public final void a() {
        ArrayList arrayList = this.a;
        for (int i = 0; i < arrayList.size(); i++) {
            ((pm) arrayList.get(i)).d.spanDrawn = false;
        }
    }

    public final void b(int i) {
        pm pmVar = (pm) this.a.remove(i);
        HashMap hashMap = this.b;
        sm smVar = (sm) hashMap.get(pmVar.c);
        if (smVar != null) {
            ArrayList arrayList = smVar.b;
            arrayList.remove(pmVar);
            smVar.a();
            if (arrayList.isEmpty()) {
                hashMap.remove(pmVar.c);
                this.c.remove(smVar);
            }
            jm jmVar = pmVar.f;
            if (jmVar != null) {
                jmVar.n(pmVar);
                return;
            }
            return;
        }
        ql4.i("!!!");
    }
}
