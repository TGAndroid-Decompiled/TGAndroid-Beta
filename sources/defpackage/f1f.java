package defpackage;

import j$.util.Objects;
import java.util.Comparator;
public abstract class f1f {
    public static final Comparator a;

    static {
        Comparator comparator;
        try {
            Object[] enumConstants = Class.forName(f1f.class.getName().concat("$UnsafeComparator")).getEnumConstants();
            Objects.requireNonNull(enumConstants);
            comparator = (Comparator) enumConstants[0];
        } catch (Throwable unused) {
            comparator = a1f.a;
        }
        a = comparator;
    }
}
