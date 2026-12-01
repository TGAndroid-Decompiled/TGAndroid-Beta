package defpackage;
public final class dr3 implements j06 {
    public static final dr3 a = new Object();
    public static final fr8 b = new fr8("kotlin.Double", er8.c);

    @Override
    public final void b(m30 m30Var, Object obj) {
        double doubleValue = ((Number) obj).doubleValue();
        kk1 kk1Var = (kk1) ((z31) m30Var.b).c;
        if (m30Var.a) {
            m30Var.k(String.valueOf(doubleValue));
        } else {
            kk1Var.c(String.valueOf(doubleValue));
        }
        if (!Double.isInfinite(doubleValue) && !Double.isNaN(doubleValue)) {
            return;
        }
        Double valueOf = Double.valueOf(doubleValue);
        String kk1Var2 = kk1Var.toString();
        throw new IllegalArgumentException("Unexpected special floating-point value " + valueOf + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) jwe.b(-1, kk1Var2)));
    }

    @Override
    public final Object c(pqf pqfVar) {
        g7c g7cVar = (g7c) pqfVar.d;
        String k = g7cVar.k();
        try {
            double parseDouble = Double.parseDouble(k);
            if (!Double.isInfinite(parseDouble) && !Double.isNaN(parseDouble)) {
                return Double.valueOf(parseDouble);
            }
            Double valueOf = Double.valueOf(parseDouble);
            g7c.m(g7cVar, "Unexpected special floating-point value " + valueOf + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            g7c.m(g7cVar, "Failed to parse type 'double' for input '" + k + '\'', 0, 6);
            throw null;
        }
    }

    @Override
    public final lda d() {
        return b;
    }
}
