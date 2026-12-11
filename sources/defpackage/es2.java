package defpackage;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
public final class es2 {
    public final String a;
    public final Set b;
    public final Set c;
    public final byte d;
    public final boolean e;
    public final ss2 f;
    public final Set g;

    public es2(String str, Set set, Set set2, int i, int i2, ss2 ss2Var, Set set3) {
        this.a = str;
        this.b = DesugarCollections.unmodifiableSet(set);
        this.c = DesugarCollections.unmodifiableSet(set2);
        this.d = i;
        this.e = i2;
        this.f = ss2Var;
        this.g = DesugarCollections.unmodifiableSet(set3);
    }

    public static ds2 a(i89 i89Var) {
        return new ds2(i89Var, new i89[0]);
    }

    public static ds2 b(Class cls) {
        return new ds2(cls, new Class[0]);
    }

    public static es2 c(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(i89.a(cls));
        for (Class cls2 : clsArr) {
            h5f.a(cls2, "Null interface");
            hashSet.add(i89.a(cls2));
        }
        return new es2(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new cs2(obj, (byte) 0), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.b.toArray()) + ">{" + ((int) this.d) + ", type=" + (this.e ? 1 : 0) + ", deps=" + Arrays.toString(this.c.toArray()) + "}";
    }
}
