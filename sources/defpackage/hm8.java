package defpackage;
public abstract class hm8 implements bm8 {
    public static final dm8 a;
    public static final hm8[] b;

    static {
        dm8 dm8Var = new dm8();
        a = dm8Var;
        b = new hm8[]{dm8Var, new hm8() {
            @Override
            public final boolean apply(Object obj) {
                return false;
            }

            @Override
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new hm8() {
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
        }, new hm8() {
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

    public static hm8 valueOf(String str) {
        return (hm8) Enum.valueOf(hm8.class, str);
    }

    public static hm8[] values() {
        return (hm8[]) b.clone();
    }
}
