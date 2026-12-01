package defpackage;
public abstract class io8 implements co8 {
    public static final eo8 a;
    public static final io8[] b;

    static {
        eo8 eo8Var = new eo8();
        a = eo8Var;
        b = new io8[]{eo8Var, new io8() {
            @Override
            public final boolean apply(Object obj) {
                return false;
            }

            @Override
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new io8() {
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
        }, new io8() {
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

    public static io8 valueOf(String str) {
        return (io8) Enum.valueOf(io8.class, str);
    }

    public static io8[] values() {
        return (io8[]) b.clone();
    }
}
