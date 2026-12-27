package defpackage;
public abstract class t09 implements n09 {
    public static final p09 a;
    public static final t09[] b;

    static {
        p09 p09Var = new p09();
        a = p09Var;
        b = new t09[]{p09Var, new t09() {
            @Override
            public final boolean apply(Object obj) {
                return false;
            }

            @Override
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new t09() {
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
        }, new t09() {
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

    public static t09 valueOf(String str) {
        return (t09) Enum.valueOf(t09.class, str);
    }

    public static t09[] values() {
        return (t09[]) b.clone();
    }
}
