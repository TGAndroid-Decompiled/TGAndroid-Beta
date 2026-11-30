package defpackage;
public abstract class gn8 implements an8 {
    public static final cn8 a;
    public static final gn8[] b;

    static {
        cn8 cn8Var = new cn8();
        a = cn8Var;
        b = new gn8[]{cn8Var, new gn8() {
            @Override
            public final boolean apply(Object obj) {
                return false;
            }

            @Override
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new gn8() {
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
        }, new gn8() {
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

    public static gn8 valueOf(String str) {
        return (gn8) Enum.valueOf(gn8.class, str);
    }

    public static gn8[] values() {
        return (gn8[]) b.clone();
    }
}
