package defpackage;

import j$.util.DesugarCollections;
import java.util.List;
public abstract class nj5 implements jh4 {
    public final String a;
    public final List b;
    public final boolean c;

    public nj5(String str, List list, boolean z) {
        this.a = str;
        this.b = DesugarCollections.unmodifiableList(list);
        this.c = z;
    }
}
