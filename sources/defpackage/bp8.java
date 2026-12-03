package defpackage;
public abstract class bp8 implements vo8 {
    public static final xo8 a;
    public static final bp8[] b;

    static {
        xo8 xo8Var = new xo8();
        a = xo8Var;
        b = new bp8[]{xo8Var, new bp8() {
            @Override
            public final boolean apply(Object obj) {
                return false;
            }

            @Override
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new bp8() {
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
        }, new bp8() {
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

    public static bp8 valueOf(String str) {
        return (bp8) Enum.valueOf(bp8.class, str);
    }

    public static bp8[] values() {
        return (bp8[]) b.clone();
    }
}
