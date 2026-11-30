package defpackage;

import java.util.LinkedHashMap;
public final class qlc {
    public final LinkedHashMap a = new LinkedHashMap();

    public final void a() {
        LinkedHashMap linkedHashMap = this.a;
        for (mlc mlcVar : linkedHashMap.values()) {
            mlcVar.a();
        }
        linkedHashMap.clear();
    }
}
