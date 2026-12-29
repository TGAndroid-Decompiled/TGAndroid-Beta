package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
public final class fk2 implements dk2, b46, z36 {
    public static final Map b;
    public final Class a;

    static {
        int i = 0;
        List b2 = on2.b(vw4.class, xw4.class, lx4.class, nx4.class, ox4.class, px4.class, qx4.class, rx4.class, sx4.class, tx4.class, ww4.class, yw4.class, zw4.class, ax4.class, bx4.class, cx4.class, dx4.class, ex4.class, fx4.class, gx4.class, ix4.class, jx4.class, kx4.class);
        ArrayList arrayList = new ArrayList(pn2.c(b2, 10));
        for (Object obj : b2) {
            int i2 = i + 1;
            if (i >= 0) {
                arrayList.add(new e88((Class) obj, Integer.valueOf(i)));
                i = i2;
            } else {
                throw new ArithmeticException("Index overflow has happened.");
            }
        }
        b = ws6.e(arrayList);
    }

    public fk2(Class cls) {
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
                return inb.j(simpleName, enclosingMethod.getName() + '$', simpleName);
            }
            Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
            if (enclosingConstructor != null) {
                return inb.j(simpleName, enclosingConstructor.getName() + '$', simpleName);
            }
            int g = inb.g(simpleName, '$', 0, 6);
            if (g == -1) {
                return simpleName;
            }
            return simpleName.substring(g + 1, simpleName.length());
        } else if (cls.isArray()) {
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (b2 = b0h.b(componentType.getName())) != null) {
                str = b2.concat("Array");
            }
            if (str == null) {
                return "Array";
            }
            return str;
        } else {
            String b3 = b0h.b(cls.getName());
            if (b3 == null) {
                return cls.getSimpleName();
            }
            return b3;
        }
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof fk2) && oth.a(this).equals(oth.a((fk2) obj))) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return oth.a(this).hashCode();
    }

    public final String toString() {
        return this.a + " (Kotlin reflection is not available)";
    }
}
