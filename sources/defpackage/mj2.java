package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
public final class mj2 implements kj2, g06, e06 {
    public static final Map b;
    public final Class a;

    static {
        int i = 0;
        List b2 = wm2.b(rt4.class, tt4.class, hu4.class, ju4.class, ku4.class, lu4.class, mu4.class, nu4.class, ou4.class, pu4.class, st4.class, ut4.class, vt4.class, wt4.class, xt4.class, yt4.class, zt4.class, au4.class, bu4.class, cu4.class, eu4.class, fu4.class, gu4.class);
        ArrayList arrayList = new ArrayList(xm2.c(b2, 10));
        for (Object obj : b2) {
            int i2 = i + 1;
            if (i >= 0) {
                arrayList.add(new z18((Class) obj, Integer.valueOf(i)));
                i = i2;
            } else {
                throw new ArithmeticException("Index overflow has happened.");
            }
        }
        b = bo6.e(arrayList);
    }

    public mj2(Class cls) {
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
                return gib.j(simpleName, enclosingMethod.getName() + '$', simpleName);
            }
            Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
            if (enclosingConstructor != null) {
                return gib.j(simpleName, enclosingConstructor.getName() + '$', simpleName);
            }
            int g = gib.g(simpleName, '$', 0, 6);
            if (g == -1) {
                return simpleName;
            }
            return simpleName.substring(g + 1, simpleName.length());
        } else if (cls.isArray()) {
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (b2 = s1e.b(componentType.getName())) != null) {
                str = b2.concat("Array");
            }
            if (str == null) {
                return "Array";
            }
            return str;
        } else {
            String b3 = s1e.b(cls.getName());
            if (b3 == null) {
                return cls.getSimpleName();
            }
            return b3;
        }
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof mj2) && lwe.a(this).equals(lwe.a((mj2) obj))) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return lwe.a(this).hashCode();
    }

    public final String toString() {
        return this.a + " (Kotlin reflection is not available)";
    }
}
