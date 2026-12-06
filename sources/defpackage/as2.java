package defpackage;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
public final class as2 {
    public final String a;
    public final Set b;
    public final Set c;
    public final byte d;
    public final boolean e;
    public final os2 f;
    public final Set g;

    public as2(String str, Set set, Set set2, int i, int i2, os2 os2Var, Set set3) {
        this.a = str;
        this.b = DesugarCollections.unmodifiableSet(set);
        this.c = DesugarCollections.unmodifiableSet(set2);
        this.d = i;
        this.e = i2;
        this.f = os2Var;
        this.g = DesugarCollections.unmodifiableSet(set3);
    }

    public static zr2 a(l79 l79Var) {
        return new zr2(l79Var, new l79[0]);
    }

    public static zr2 b(Class cls) {
        return new zr2(cls, new Class[0]);
    }

    public static as2 c(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(l79.a(cls));
        for (Class cls2 : clsArr) {
            v4f.a(cls2, "Null interface");
            hashSet.add(l79.a(cls2));
        }
        return new as2(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new yr2(obj, (byte) 0), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.b.toArray()) + ">{" + ((int) this.d) + ", type=" + (this.e ? 1 : 0) + ", deps=" + Arrays.toString(this.c.toArray()) + "}";
    }
}
