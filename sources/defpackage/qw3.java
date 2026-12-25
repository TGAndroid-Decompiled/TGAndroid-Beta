package defpackage;
public final class qw3 implements fa6 {
    public static final qw3 a = new Object();
    public static final u29 b = new u29("kotlin.Double", t29.c);

    @Override
    public final void b(u50 u50Var, Object obj) {
        double doubleValue = ((Number) obj).doubleValue();
        an1 an1Var = (an1) ((l61) u50Var.b).c;
        if (u50Var.a) {
            u50Var.k(String.valueOf(doubleValue));
        } else {
            an1Var.c(String.valueOf(doubleValue));
        }
        if (!Double.isInfinite(doubleValue) && !Double.isNaN(doubleValue)) {
            return;
        }
        Double valueOf = Double.valueOf(doubleValue);
        String an1Var2 = an1Var.toString();
        throw new IllegalArgumentException("Unexpected special floating-point value " + valueOf + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) pef.b(-1, an1Var2)));
    }

    @Override
    public final Object c(l7g l7gVar) {
        rlc rlcVar = (rlc) l7gVar.d;
        String k = rlcVar.k();
        try {
            double parseDouble = Double.parseDouble(k);
            if (!Double.isInfinite(parseDouble) && !Double.isNaN(parseDouble)) {
                return Double.valueOf(parseDouble);
            }
            Double valueOf = Double.valueOf(parseDouble);
            rlc.m(rlcVar, "Unexpected special floating-point value " + valueOf + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            rlc.m(rlcVar, "Failed to parse type 'double' for input '" + k + '\'', 0, 6);
            throw null;
        }
    }

    @Override
    public final fqa d() {
        return b;
    }
}
