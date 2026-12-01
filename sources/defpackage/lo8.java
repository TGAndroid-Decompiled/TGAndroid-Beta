package defpackage;
public abstract class lo8 implements fo8 {
    public static final ho8 a;
    public static final lo8[] b;

    static {
        ho8 ho8Var = new ho8();
        a = ho8Var;
        b = new lo8[]{ho8Var, new lo8() {
            @Override
            public final boolean apply(Object obj) {
                return false;
            }

            @Override
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new lo8() {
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
        }, new lo8() {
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

    public static lo8 valueOf(String str) {
        return (lo8) Enum.valueOf(lo8.class, str);
    }

    public static lo8[] values() {
        return (lo8[]) b.clone();
    }
}
