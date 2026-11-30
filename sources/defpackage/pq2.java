package defpackage;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
public final class pq2 {
    public final String a;
    public final Set b;
    public final Set c;
    public final byte d;
    public final boolean e;
    public final dr2 f;
    public final Set g;

    public pq2(String str, Set set, Set set2, int i, int i2, dr2 dr2Var, Set set3) {
        this.a = str;
        this.b = DesugarCollections.unmodifiableSet(set);
        this.c = DesugarCollections.unmodifiableSet(set2);
        this.d = i;
        this.e = i2;
        this.f = dr2Var;
        this.g = DesugarCollections.unmodifiableSet(set3);
    }

    public static oq2 a(y39 y39Var) {
        return new oq2(y39Var, new y39[0]);
    }

    public static oq2 b(Class cls) {
        return new oq2(cls, new Class[0]);
    }

    public static pq2 c(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(y39.a(cls));
        for (Class cls2 : clsArr) {
            v0f.a(cls2, "Null interface");
            hashSet.add(y39.a(cls2));
        }
        return new pq2(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new nq2(obj, (byte) 0), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.b.toArray()) + ">{" + ((int) this.d) + ", type=" + (this.e ? 1 : 0) + ", deps=" + Arrays.toString(this.c.toArray()) + "}";
    }
}
