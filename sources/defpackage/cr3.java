package defpackage;
public final class cr3 implements i06 {
    public static final cr3 a = new Object();
    public static final gr8 b = new gr8("kotlin.Double", fr8.c);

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
        throw new IllegalArgumentException("Unexpected special floating-point value " + valueOf + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) kwe.b(-1, kk1Var2)));
    }

    @Override
    public final Object c(qqf qqfVar) {
        i7c i7cVar = (i7c) qqfVar.d;
        String k = i7cVar.k();
        try {
            double parseDouble = Double.parseDouble(k);
            if (!Double.isInfinite(parseDouble) && !Double.isNaN(parseDouble)) {
                return Double.valueOf(parseDouble);
            }
            Double valueOf = Double.valueOf(parseDouble);
            i7c.m(i7cVar, "Unexpected special floating-point value " + valueOf + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            i7c.m(i7cVar, "Failed to parse type 'double' for input '" + k + '\'', 0, 6);
            throw null;
        }
    }

    @Override
    public final mda d() {
        return b;
    }
}
