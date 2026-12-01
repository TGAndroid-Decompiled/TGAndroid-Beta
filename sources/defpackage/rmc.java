package defpackage;

import java.util.LinkedHashMap;
public final class rmc {
    public final LinkedHashMap a = new LinkedHashMap();

    public final void a() {
        LinkedHashMap linkedHashMap = this.a;
        for (nmc nmcVar : linkedHashMap.values()) {
            nmcVar.a();
        }
        linkedHashMap.clear();
    }
}
