package defpackage;

import java.util.LinkedHashMap;
public final class ppc {
    public final LinkedHashMap a = new LinkedHashMap();

    public final void a() {
        LinkedHashMap linkedHashMap = this.a;
        for (lpc lpcVar : linkedHashMap.values()) {
            lpcVar.a();
        }
        linkedHashMap.clear();
    }
}
