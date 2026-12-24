package defpackage;
public abstract class iu8 implements cu8 {
    public static final eu8 a;
    public static final iu8[] b;

    static {
        eu8 eu8Var = new eu8();
        a = eu8Var;
        b = new iu8[]{eu8Var, new iu8() {
            @Override
            public final boolean apply(Object obj) {
                return false;
            }

            @Override
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new iu8() {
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
        }, new iu8() {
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

    public static iu8 valueOf(String str) {
        return (iu8) Enum.valueOf(iu8.class, str);
    }

    public static iu8[] values() {
        return (iu8[]) b.clone();
    }
}
