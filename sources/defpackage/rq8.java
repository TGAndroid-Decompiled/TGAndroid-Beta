package defpackage;
public abstract class rq8 implements lq8 {
    public static final nq8 a;
    public static final rq8[] b;

    static {
        nq8 nq8Var = new nq8();
        a = nq8Var;
        b = new rq8[]{nq8Var, new rq8() {
            @Override
            public final boolean apply(Object obj) {
                return false;
            }

            @Override
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new rq8() {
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
        }, new rq8() {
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

    public static rq8 valueOf(String str) {
        return (rq8) Enum.valueOf(rq8.class, str);
    }

    public static rq8[] values() {
        return (rq8[]) b.clone();
    }
}
