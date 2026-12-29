package defpackage;

import j$.util.Objects;
import java.util.Comparator;
public abstract class neh {
    public static final Comparator a;

    static {
        Comparator comparator;
        try {
            Object[] enumConstants = Class.forName(neh.class.getName().concat("$UnsafeComparator")).getEnumConstants();
            Objects.requireNonNull(enumConstants);
            comparator = (Comparator) enumConstants[0];
        } catch (Throwable unused) {
            comparator = ieh.a;
        }
        a = comparator;
    }
}
