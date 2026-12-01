package defpackage;
public abstract class mo8 implements go8 {
    public static final io8 a;
    public static final mo8[] b;

    static {
        io8 io8Var = new io8();
        a = io8Var;
        b = new mo8[]{io8Var, new mo8() {
            @Override
            public final boolean apply(Object obj) {
                return false;
            }

            @Override
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new mo8() {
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
        }, new mo8() {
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

    public static mo8 valueOf(String str) {
        return (mo8) Enum.valueOf(mo8.class, str);
    }

    public static mo8[] values() {
        return (mo8[]) b.clone();
    }
}
