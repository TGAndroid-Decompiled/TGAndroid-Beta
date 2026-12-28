package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashSet;
public final class f8a implements d8f {
    public final byte a;
    public final LinkedHashSet b;
    public final Runnable c;

    public f8a(LinkedHashSet linkedHashSet, Runnable runnable, byte b) {
        this.a = b;
        this.b = linkedHashSet;
        this.c = runnable;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        Runnable runnable = this.c;
        LinkedHashSet linkedHashSet = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                if (arrayList != null) {
                    linkedHashSet.addAll(arrayList);
                }
                runnable.run();
                return;
            default:
                jzb jzbVar = (jzb) obj;
                if (jzbVar != null) {
                    linkedHashSet.addAll(jzbVar.document_id);
                }
                runnable.run();
                return;
        }
    }
}
