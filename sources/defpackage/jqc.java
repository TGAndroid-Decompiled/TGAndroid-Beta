package defpackage;

import java.util.LinkedHashMap;
public final class jqc {
    public final LinkedHashMap a = new LinkedHashMap();

    public final void a() {
        LinkedHashMap linkedHashMap = this.a;
        for (fqc fqcVar : linkedHashMap.values()) {
            fqcVar.a();
        }
        linkedHashMap.clear();
    }
}
