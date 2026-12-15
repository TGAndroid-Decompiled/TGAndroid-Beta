package defpackage;
public abstract class qs8 implements ks8 {
    public static final ms8 a;
    public static final qs8[] b;

    static {
        ms8 ms8Var = new ms8();
        a = ms8Var;
        b = new qs8[]{ms8Var, new qs8() {
            @Override
            public final boolean apply(Object obj) {
                return false;
            }

            @Override
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new qs8() {
            @Override
            public final boolean apply(Object obj) {
                if (obj == null) {
                    return true;
                }
                return false;
            }

            @Override
            public final String toString() {
                return "Predicates.isNull()";
            }
        }, new qs8() {
            @Override
            public final boolean apply(Object obj) {
                if (obj != null) {
                    return true;
                }
                return false;
            }

            @Override
            public final String toString() {
                return "Predicates.notNull()";
            }
        }};
    }

    public static qs8 valueOf(String str) {
        return (qs8) Enum.valueOf(qs8.class, str);
    }

    public static qs8[] values() {
        return (qs8[]) b.clone();
    }
}
