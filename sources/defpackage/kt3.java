package defpackage;
public final class kt3 implements d46 {
    public static final kt3 a = new Object();
    public static final cv8 b = new cv8("kotlin.Double", bv8.c);

    @Override
    public final void b(d50 d50Var, Object obj) {
        double doubleValue = ((Number) obj).doubleValue();
        ll1 ll1Var = (ll1) ((e51) d50Var.b).c;
        if (d50Var.a) {
            d50Var.k(String.valueOf(doubleValue));
        } else {
            ll1Var.c(String.valueOf(doubleValue));
        }
        if (!Double.isInfinite(doubleValue) && !Double.isNaN(doubleValue)) {
            return;
        }
        Double valueOf = Double.valueOf(doubleValue);
        String ll1Var2 = ll1Var.toString();
        throw new IllegalArgumentException("Unexpected special floating-point value " + valueOf + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) uph.b(-1, ll1Var2)));
    }

    @Override
    public final Object c(iii iiiVar) {
        gxe gxeVar = (gxe) iiiVar.d;
        String l = gxeVar.l();
        try {
            double parseDouble = Double.parseDouble(l);
            if (!Double.isInfinite(parseDouble) && !Double.isNaN(parseDouble)) {
                return Double.valueOf(parseDouble);
            }
            Double valueOf = Double.valueOf(parseDouble);
            gxe.n(gxeVar, "Unexpected special floating-point value " + valueOf + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            gxe.n(gxeVar, "Failed to parse type 'double' for input '" + l + '\'', 0, 6);
            throw null;
        }
    }

    @Override
    public final uga d() {
        return b;
    }
}
