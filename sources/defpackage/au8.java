package defpackage;
public abstract class au8 implements ut8 {
    public static final wt8 a;
    public static final au8[] b;

    static {
        wt8 wt8Var = new wt8();
        a = wt8Var;
        b = new au8[]{wt8Var, new au8() {
            @Override
            public final boolean apply(Object obj) {
                return false;
            }

            @Override
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new au8() {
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
        }, new au8() {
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

    public static au8 valueOf(String str) {
        return (au8) Enum.valueOf(au8.class, str);
    }

    public static au8[] values() {
        return (au8[]) b.clone();
    }
}
