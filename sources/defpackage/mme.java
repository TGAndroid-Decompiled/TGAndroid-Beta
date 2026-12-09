package defpackage;

import j$.util.Objects;
import java.util.Comparator;
public abstract class mme {
    public static final Comparator a;

    static {
        Comparator comparator;
        try {
            Object[] enumConstants = Class.forName(mme.class.getName().concat("$UnsafeComparator")).getEnumConstants();
            Objects.requireNonNull(enumConstants);
            comparator = (Comparator) enumConstants[0];
        } catch (Throwable unused) {
            comparator = hme.a;
        }
        a = comparator;
    }
}
