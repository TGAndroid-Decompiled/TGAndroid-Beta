package defpackage;
public final class lt3 implements e46 {
    public static final lt3 a = new Object();
    public static final vw8 b = new vw8("kotlin.Double", uw8.c);

    @Override
    public final void b(d50 d50Var, Object obj) {
        double doubleValue = ((Number) obj).doubleValue();
        ml1 ml1Var = (ml1) ((f51) d50Var.b).c;
        if (d50Var.a) {
            d50Var.k(String.valueOf(doubleValue));
        } else {
            ml1Var.c(String.valueOf(doubleValue));
        }
        if (!Double.isInfinite(doubleValue) && !Double.isNaN(doubleValue)) {
            return;
        }
        Double valueOf = Double.valueOf(doubleValue);
        String ml1Var2 = ml1Var.toString();
        throw new IllegalArgumentException("Unexpected special floating-point value " + valueOf + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) nth.b(-1, ml1Var2)));
    }

    @Override
    public final Object c(cmi cmiVar) {
        fs6 fs6Var = (fs6) cmiVar.d;
        String l = fs6Var.l();
        try {
            double parseDouble = Double.parseDouble(l);
            if (!Double.isInfinite(parseDouble) && !Double.isNaN(parseDouble)) {
                return Double.valueOf(parseDouble);
            }
            Double valueOf = Double.valueOf(parseDouble);
            fs6.n(fs6Var, "Unexpected special floating-point value " + valueOf + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            fs6.n(fs6Var, "Failed to parse type 'double' for input '" + l + '\'', 0, 6);
            throw null;
        }
    }

    @Override
    public final oia d() {
        return b;
    }
}
