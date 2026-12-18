package defpackage;

import j$.util.DesugarCollections;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
public final class vt2 {
    public final String a;
    public final Set b;
    public final Set c;
    public final byte d;
    public final boolean e;
    public final ju2 f;
    public final Set g;

    public vt2(String str, Set set, Set set2, int i, int i2, ju2 ju2Var, Set set3) {
        this.a = str;
        this.b = DesugarCollections.unmodifiableSet(set);
        this.c = DesugarCollections.unmodifiableSet(set2);
        this.d = i;
        this.e = i2;
        this.f = ju2Var;
        this.g = DesugarCollections.unmodifiableSet(set3);
    }

    public static ut2 a(kg9 kg9Var) {
        return new ut2(kg9Var, new kg9[0]);
    }

    public static ut2 b(Class cls) {
        return new ut2(cls, new Class[0]);
    }

    public static vt2 c(Object obj, Class cls, Class... clsArr) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(kg9.a(cls));
        for (Class cls2 : clsArr) {
            pif.a(cls2, "Null interface");
            hashSet.add(kg9.a(cls2));
        }
        return new vt2(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new tt2(obj, (byte) 0), hashSet3);
    }

    public final String toString() {
        return "Component<" + Arrays.toString(this.b.toArray()) + ">{" + ((int) this.d) + ", type=" + (this.e ? 1 : 0) + ", deps=" + Arrays.toString(this.c.toArray()) + "}";
    }
}
