package defpackage;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
public final class oq2 {
    public final String a;
    public final Set b;
    public final Set c;
    public final byte d;
    public final boolean e;
    public final cr2 f;
    public final Set g;

    public oq2(String str, Set set, Set set2, int i, int i2, cr2 cr2Var, Set set3) {
        this.a = str;
        this.b = DesugarCollections.unmodifiableSet(set);
        this.c = DesugarCollections.unmodifiableSet(set2);
        this.d = i;
        this.e = i2;
        this.f = cr2Var;
        this.g = DesugarCollections.unmodifiableSet(set3);
    }

    public static nq2 a(q29 q29Var) {
        return new nq2(q29Var, new q29[0]);
    }

    public static nq2 b(Class cls) {
        return new nq2(cls, new Class[0]);
    }

    public static oq2 c(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(q29.a(cls));
        for (Class cls2 : clsArr) {
            bze.a(cls2, "Null interface");
            hashSet.add(q29.a(cls2));
        }
        return new oq2(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new mq2(obj, (byte) 0), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.b.toArray()) + ">{" + ((int) this.d) + ", type=" + (this.e ? 1 : 0) + ", deps=" + Arrays.toString(this.c.toArray()) + "}";
    }
}
