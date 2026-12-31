package defpackage;
public abstract class dp8 implements xo8 {
    public static final zo8 a;
    public static final dp8[] b;

    static {
        zo8 zo8Var = new zo8();
        a = zo8Var;
        b = new dp8[]{zo8Var, new dp8() {
            @Override
            public final boolean apply(Object obj) {
                return false;
            }

            @Override
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new dp8() {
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
        }, new dp8() {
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

    public static dp8 valueOf(String str) {
        return (dp8) Enum.valueOf(dp8.class, str);
    }

    public static dp8[] values() {
        return (dp8[]) b.clone();
    }
}
