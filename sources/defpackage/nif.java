package defpackage;

import java.util.LinkedHashMap;
public final class nif {
    public final LinkedHashMap a = new LinkedHashMap();

    public final void a() {
        LinkedHashMap linkedHashMap = this.a;
        for (hif hifVar : linkedHashMap.values()) {
            hifVar.a();
        }
        linkedHashMap.clear();
    }
}
