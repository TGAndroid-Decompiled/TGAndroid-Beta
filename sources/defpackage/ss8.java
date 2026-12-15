package defpackage;
public abstract class ss8 implements ms8 {
    public static final os8 a;
    public static final ss8[] b;

    static {
        os8 os8Var = new os8();
        a = os8Var;
        b = new ss8[]{os8Var, new ss8() {
            @Override
            public final boolean apply(Object obj) {
                return false;
            }

            @Override
            public final String toString() {
                return "Predicates.alwaysFalse()";
            }
        }, new ss8() {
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
        }, new ss8() {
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

    public static ss8 valueOf(String str) {
        return (ss8) Enum.valueOf(ss8.class, str);
    }

    public static ss8[] values() {
        return (ss8[]) b.clone();
    }
}
