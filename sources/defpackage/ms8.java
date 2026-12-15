package defpackage;
public abstract class ms8 implements gs8 {
    public static final is8 a;
    public static final ms8[] b;

    static {
        is8 is8Var = new is8();
        a = is8Var;
        b = new ms8[]{is8Var, new ms8() {
            @Override
            public final boolean apply(Object obj) {
                return false;
            }

            @Override
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new ms8() {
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
        }, new ms8() {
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

    public static ms8 valueOf(String str) {
        return (ms8) Enum.valueOf(ms8.class, str);
    }

    public static ms8[] values() {
        return (ms8[]) b.clone();
    }
}
