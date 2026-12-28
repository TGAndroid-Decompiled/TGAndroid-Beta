package defpackage;
public abstract class is8 implements cs8 {
    public static final es8 a;
    public static final is8[] b;

    static {
        es8 es8Var = new es8();
        a = es8Var;
        b = new is8[]{es8Var, new is8() {
            @Override
            public final boolean apply(Object obj) {
                return false;
            }

            @Override
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new is8() {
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
        }, new is8() {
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

    public static is8 valueOf(String str) {
        return (is8) Enum.valueOf(is8.class, str);
    }

    public static is8[] values() {
        return (is8[]) b.clone();
    }
}
