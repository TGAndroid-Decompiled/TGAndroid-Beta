package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
public final class jn {
    public ArrayList a;
    public HashMap b;
    public ArrayList c;

    public final void a() {
        ArrayList arrayList = this.a;
        for (int i = 0; i < arrayList.size(); i++) {
            ((in) arrayList.get(i)).d.spanDrawn = false;
        }
    }

    public final void b(int i) {
        in inVar = (in) this.a.remove(i);
        HashMap hashMap = this.b;
        ln lnVar = (ln) hashMap.get(inVar.c);
        if (lnVar != null) {
            ArrayList arrayList = lnVar.b;
            arrayList.remove(inVar);
            if (arrayList.isEmpty()) {
                hashMap.remove(inVar.c);
                this.c.remove(lnVar);
            }
            cn cnVar = inVar.f;
            if (cnVar != null) {
                cnVar.n(inVar);
                return;
            }
            return;
        }
        gn4.h("!!!");
    }
}
