package defpackage;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
public final class ir2 {
    public final String a;
    public final Set b;
    public final Set c;
    public final byte d;
    public final boolean e;
    public final wr2 f;
    public final Set g;

    public ir2(String str, Set set, Set set2, int i, int i2, wr2 wr2Var, Set set3) {
        this.a = str;
        this.b = DesugarCollections.unmodifiableSet(set);
        this.c = DesugarCollections.unmodifiableSet(set2);
        this.d = i;
        this.e = i2;
        this.f = wr2Var;
        this.g = DesugarCollections.unmodifiableSet(set3);
    }

    public static hr2 a(x49 x49Var) {
        return new hr2(x49Var, new x49[0]);
    }

    public static hr2 b(Class cls) {
        return new hr2(cls, new Class[0]);
    }

    public static ir2 c(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(x49.a(cls));
        for (Class cls2 : clsArr) {
            v1f.a(cls2, "Null interface");
            hashSet.add(x49.a(cls2));
        }
        return new ir2(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new gr2(obj, (byte) 0), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.b.toArray()) + ">{" + ((int) this.d) + ", type=" + (this.e ? 1 : 0) + ", deps=" + Arrays.toString(this.c.toArray()) + "}";
    }
}
