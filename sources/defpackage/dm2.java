package defpackage;

import java.util.Collection;
public abstract class dm2 extends cm2 {
    public static int c(Iterable iterable, int i) {
        iterable.getClass();
        if (iterable instanceof Collection) {
            return ((Collection) iterable).size();
        }
        return i;
    }
}
