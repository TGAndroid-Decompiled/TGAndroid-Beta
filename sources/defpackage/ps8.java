package defpackage;
public abstract class ps8 implements js8 {
    public static final ls8 a;
    public static final ps8[] b;

    static {
        ls8 ls8Var = new ls8();
        a = ls8Var;
        b = new ps8[]{ls8Var, new ps8() {
            @Override
            public final boolean apply(Object obj) {
                return false;
            }

            @Override
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new ps8() {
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
        }, new ps8() {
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

    public static ps8 valueOf(String str) {
        return (ps8) Enum.valueOf(ps8.class, str);
    }

    public static ps8[] values() {
        return (ps8[]) b.clone();
    }
}
