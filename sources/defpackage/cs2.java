package defpackage;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
public final class cs2 {
    public final String a;
    public final Set b;
    public final Set c;
    public final byte d;
    public final boolean e;
    public final qs2 f;
    public final Set g;

    public cs2(String str, Set set, Set set2, int i, int i2, qs2 qs2Var, Set set3) {
        this.a = str;
        this.b = DesugarCollections.unmodifiableSet(set);
        this.c = DesugarCollections.unmodifiableSet(set2);
        this.d = i;
        this.e = i2;
        this.f = qs2Var;
        this.g = DesugarCollections.unmodifiableSet(set3);
    }

    public static bs2 a(sa9 sa9Var) {
        return new bs2(sa9Var, new sa9[0]);
    }

    public static bs2 b(Class cls) {
        return new bs2(cls, new Class[0]);
    }

    public static cs2 c(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(sa9.a(cls));
        for (Class cls2 : clsArr) {
            xyh.a(cls2, "Null interface");
            hashSet.add(sa9.a(cls2));
        }
        return new cs2(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new as2(obj, (byte) 0), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.b.toArray()) + ">{" + ((int) this.d) + ", type=" + (this.e ? 1 : 0) + ", deps=" + Arrays.toString(this.c.toArray()) + "}";
    }
}
