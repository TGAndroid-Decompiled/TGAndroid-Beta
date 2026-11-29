package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class dn {
    public ArrayList a;
    public HashMap b;
    public ArrayList c;

    public final void a() {
        ArrayList arrayList = this.a;
        for (int i = 0; i < arrayList.size(); i++) {
            ((cn) arrayList.get(i)).d.spanDrawn = false;
        }
    }

    public final void b(int i) {
        cn cnVar = (cn) this.a.remove(i);
        HashMap hashMap = this.b;
        fn fnVar = (fn) hashMap.get(cnVar.c);
        if (fnVar != null) {
            ArrayList arrayList = fnVar.b;
            arrayList.remove(cnVar);
            fnVar.a();
            if (arrayList.isEmpty()) {
                hashMap.remove(cnVar.c);
                this.c.remove(fnVar);
            }
            wm wmVar = cnVar.f;
            if (wmVar != null) {
                wmVar.n(cnVar);
                return;
            }
            return;
        }
        qj4.k("!!!");
    }
}
