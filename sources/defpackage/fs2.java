package defpackage;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
public final class fs2 {
    public final String a;
    public final Set b;
    public final Set c;
    public final byte d;
    public final boolean e;
    public final ts2 f;
    public final Set g;

    public fs2(String str, Set set, Set set2, int i, int i2, ts2 ts2Var, Set set3) {
        this.a = str;
        this.b = DesugarCollections.unmodifiableSet(set);
        this.c = DesugarCollections.unmodifiableSet(set2);
        this.d = i;
        this.e = i2;
        this.f = ts2Var;
        this.g = DesugarCollections.unmodifiableSet(set3);
    }

    public static es2 a(r89 r89Var) {
        return new es2(r89Var, new r89[0]);
    }

    public static es2 b(Class cls) {
        return new es2(cls, new Class[0]);
    }

    public static fs2 c(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(r89.a(cls));
        for (Class cls2 : clsArr) {
            q5f.a(cls2, "Null interface");
            hashSet.add(r89.a(cls2));
        }
        return new fs2(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new ds2(obj, (byte) 0), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.b.toArray()) + ">{" + ((int) this.d) + ", type=" + (this.e ? 1 : 0) + ", deps=" + Arrays.toString(this.c.toArray()) + "}";
    }
}
