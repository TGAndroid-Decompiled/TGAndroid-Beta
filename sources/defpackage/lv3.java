package defpackage;
public final class lv3 implements a96 {
    public static final lv3 a = new Object();
    public static final h29 b = new h29("kotlin.Double", g29.c);

    @Override
    public final void b(u40 u40Var, Object obj) {
        double doubleValue = ((Number) obj).doubleValue();
        em1 em1Var = (em1) ((n51) u40Var.b).c;
        if (u40Var.a) {
            u40Var.k(String.valueOf(doubleValue));
        } else {
            em1Var.c(String.valueOf(doubleValue));
        }
        if (!Double.isInfinite(doubleValue) && !Double.isNaN(doubleValue)) {
            return;
        }
        Double valueOf = Double.valueOf(doubleValue);
        String em1Var2 = em1Var.toString();
        throw new IllegalArgumentException("Unexpected special floating-point value " + valueOf + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) edf.b(-1, em1Var2)));
    }

    @Override
    public final Object c(i6g i6gVar) {
        sw6 sw6Var = (sw6) i6gVar.d;
        String k = sw6Var.k();
        try {
            double parseDouble = Double.parseDouble(k);
            if (!Double.isInfinite(parseDouble) && !Double.isNaN(parseDouble)) {
                return Double.valueOf(parseDouble);
            }
            Double valueOf = Double.valueOf(parseDouble);
            sw6.m(sw6Var, "Unexpected special floating-point value " + valueOf + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            sw6.m(sw6Var, "Failed to parse type 'double' for input '" + k + '\'', 0, 6);
            throw null;
        }
    }

    @Override
    public final opa d() {
        return b;
    }
}
