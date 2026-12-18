package defpackage;
public abstract class jz8 implements dz8 {
    public static final fz8 a;
    public static final jz8[] b;

    static {
        fz8 fz8Var = new fz8();
        a = fz8Var;
        b = new jz8[]{fz8Var, new jz8() {
            @Override
            public final boolean apply(Object obj) {
                return false;
            }

            @Override
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new jz8() {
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
        }, new jz8() {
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

    public static jz8 valueOf(String str) {
        return (jz8) Enum.valueOf(jz8.class, str);
    }

    public static jz8[] values() {
        return (jz8[]) b.clone();
    }
}
