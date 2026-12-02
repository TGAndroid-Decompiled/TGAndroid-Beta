package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class km {
    public ArrayList a;
    public HashMap b;
    public ArrayList c;

    public final void a() {
        ArrayList arrayList = this.a;
        for (int i = 0; i < arrayList.size(); i++) {
            ((jm) arrayList.get(i)).d.spanDrawn = false;
        }
    }

    public final void b(int i) {
        jm jmVar = (jm) this.a.remove(i);
        HashMap hashMap = this.b;
        mm mmVar = (mm) hashMap.get(jmVar.c);
        if (mmVar != null) {
            ArrayList arrayList = mmVar.b;
            arrayList.remove(jmVar);
            mmVar.a();
            if (arrayList.isEmpty()) {
                hashMap.remove(jmVar.c);
                this.c.remove(mmVar);
            }
            dm dmVar = jmVar.f;
            if (dmVar != null) {
                dmVar.n(jmVar);
                return;
            }
            return;
        }
        el4.i("!!!");
    }
}
