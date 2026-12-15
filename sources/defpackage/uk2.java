package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
public final class uk2 implements sk2, t36, r36 {
    public static final Map b;
    public final Class a;

    static {
        int i = 0;
        List b2 = fo2.b(tv4.class, vv4.class, jw4.class, lw4.class, mw4.class, nw4.class, ow4.class, pw4.class, qw4.class, rw4.class, uv4.class, wv4.class, xv4.class, yv4.class, zv4.class, aw4.class, bw4.class, cw4.class, dw4.class, ew4.class, gw4.class, hw4.class, iw4.class);
        ArrayList arrayList = new ArrayList(go2.c(b2, 10));
        for (Object obj : b2) {
            int i2 = i + 1;
            if (i >= 0) {
                arrayList.add(new i68((Class) obj, Integer.valueOf(i)));
                i = i2;
            } else {
                throw new ArithmeticException("Index overflow has happened.");
            }
        }
        b = qr6.e(arrayList);
    }

    public uk2(Class cls) {
        cls.getClass();
        this.a = cls;
    }

    @Override
    public final Class a() {
        return this.a;
    }

    public final String b() {
        String b2;
        Class cls = this.a;
        cls.getClass();
        String str = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (cls.isLocalClass()) {
            String simpleName = cls.getSimpleName();
            Method enclosingMethod = cls.getEnclosingMethod();
            if (enclosingMethod != null) {
                return knb.j(simpleName, enclosingMethod.getName() + '$', simpleName);
            }
            Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
            if (enclosingConstructor != null) {
                return knb.j(simpleName, enclosingConstructor.getName() + '$', simpleName);
            }
            int g = knb.g(simpleName, '$', 0, 6);
            if (g == -1) {
                return simpleName;
            }
            return simpleName.substring(g + 1, simpleName.length());
        } else if (cls.isArray()) {
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (b2 = l7e.b(componentType.getName())) != null) {
                str = b2.concat("Array");
            }
            if (str == null) {
                return "Array";
            }
            return str;
        } else {
            String b3 = l7e.b(cls.getName());
            if (b3 == null) {
                return cls.getSimpleName();
            }
            return b3;
        }
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof uk2) && d2f.a(this).equals(d2f.a((uk2) obj))) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return d2f.a(this).hashCode();
    }

    public final String toString() {
        return this.a + " (Kotlin reflection is not available)";
    }
}
