package defpackage;
public abstract class mr8 implements gr8 {
    public static final ir8 a;
    public static final mr8[] b;

    static {
        ir8 ir8Var = new ir8();
        a = ir8Var;
        b = new mr8[]{ir8Var, new mr8() {
            @Override
            public final boolean apply(Object obj) {
                return false;
            }

            @Override
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new mr8() {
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
        }, new mr8() {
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

    public static mr8 valueOf(String str) {
        return (mr8) Enum.valueOf(mr8.class, str);
    }

    public static mr8[] values() {
        return (mr8[]) b.clone();
    }
}
