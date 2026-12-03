package defpackage;
public abstract class ap8 implements uo8 {
    public static final wo8 a;
    public static final ap8[] b;

    static {
        wo8 wo8Var = new wo8();
        a = wo8Var;
        b = new ap8[]{wo8Var, new ap8() {
            @Override
            public final boolean apply(Object obj) {
                return false;
            }

            @Override
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new ap8() {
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
        }, new ap8() {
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

    public static ap8 valueOf(String str) {
        return (ap8) Enum.valueOf(ap8.class, str);
    }

    public static ap8[] values() {
        return (ap8[]) b.clone();
    }
}
