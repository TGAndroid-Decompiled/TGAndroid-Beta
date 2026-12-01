package defpackage;

import java.util.LinkedHashMap;
public final class umc {
    public final LinkedHashMap a = new LinkedHashMap();

    public final void a() {
        LinkedHashMap linkedHashMap = this.a;
        for (qmc qmcVar : linkedHashMap.values()) {
            qmcVar.a();
        }
        linkedHashMap.clear();
    }
}
