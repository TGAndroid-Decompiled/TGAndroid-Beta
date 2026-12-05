package defpackage;

import java.util.LinkedHashMap;
public final class ipc {
    public final LinkedHashMap a = new LinkedHashMap();

    public final void a() {
        LinkedHashMap linkedHashMap = this.a;
        for (epc epcVar : linkedHashMap.values()) {
            epcVar.a();
        }
        linkedHashMap.clear();
    }
}
