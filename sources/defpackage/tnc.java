package defpackage;

import java.util.LinkedHashMap;
public final class tnc {
    public final LinkedHashMap a = new LinkedHashMap();

    public final void a() {
        LinkedHashMap linkedHashMap = this.a;
        for (pnc pncVar : linkedHashMap.values()) {
            pncVar.a();
        }
        linkedHashMap.clear();
    }
}
