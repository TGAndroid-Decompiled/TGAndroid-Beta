package defpackage;
public abstract class kq8 implements eq8 {
    public static final gq8 a;
    public static final kq8[] b;

    static {
        gq8 gq8Var = new gq8();
        a = gq8Var;
        b = new kq8[]{gq8Var, new kq8() {
            @Override
            public final boolean apply(Object obj) {
                return false;
            }

            @Override
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new kq8() {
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
        }, new kq8() {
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

    public static kq8 valueOf(String str) {
        return (kq8) Enum.valueOf(kq8.class, str);
    }

    public static kq8[] values() {
        return (kq8[]) b.clone();
    }
}
