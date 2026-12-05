package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class lm {
    public ArrayList a;
    public HashMap b;
    public ArrayList c;

    public final void a() {
        ArrayList arrayList = this.a;
        for (int i = 0; i < arrayList.size(); i++) {
            ((km) arrayList.get(i)).d.spanDrawn = false;
        }
    }

    public final void b(int i) {
        km kmVar = (km) this.a.remove(i);
        HashMap hashMap = this.b;
        nm nmVar = (nm) hashMap.get(kmVar.c);
        if (nmVar != null) {
            ArrayList arrayList = nmVar.b;
            arrayList.remove(kmVar);
            nmVar.a();
            if (arrayList.isEmpty()) {
                hashMap.remove(kmVar.c);
                this.c.remove(nmVar);
            }
            em emVar = kmVar.f;
            if (emVar != null) {
                emVar.n(kmVar);
                return;
            }
            return;
        }
        ol4.i("!!!");
    }
}
