package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class vt5 implements cp4 {
    public final String a;
    public final List b;
    public final boolean c;

    public vt5(String str, List list, boolean z) {
        this.a = str;
        this.b = DesugarCollections.unmodifiableList(list);
        this.c = z;
    }
}
