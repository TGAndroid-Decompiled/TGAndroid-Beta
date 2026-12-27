package defpackage;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
public final class qu2 {
    public final String a;
    public final Set b;
    public final Set c;
    public final byte d;
    public final boolean e;
    public final ev2 f;
    public final Set g;

    public qu2(String str, Set set, Set set2, int i, int i2, ev2 ev2Var, Set set3) {
        this.a = str;
        this.b = DesugarCollections.unmodifiableSet(set);
        this.c = DesugarCollections.unmodifiableSet(set2);
        this.d = i;
        this.e = i2;
        this.f = ev2Var;
        this.g = DesugarCollections.unmodifiableSet(set3);
    }

    public static pu2 a(yh9 yh9Var) {
        return new pu2(yh9Var, new yh9[0]);
    }

    public static pu2 b(Class cls) {
        return new pu2(cls, new Class[0]);
    }

    public static qu2 c(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(yh9.a(cls));
        for (Class cls2 : clsArr) {
            k4h.a(cls2, "Null interface");
            hashSet.add(yh9.a(cls2));
        }
        return new qu2(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new ou2(obj, (byte) 0), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.b.toArray()) + ">{" + ((int) this.d) + ", type=" + (this.e ? 1 : 0) + ", deps=" + Arrays.toString(this.c.toArray()) + "}";
    }
}
