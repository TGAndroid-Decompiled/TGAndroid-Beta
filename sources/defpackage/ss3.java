package defpackage;
public final class ss3 implements r36 {
    public static final ss3 a = new Object();
    public static final iv8 b = new iv8("kotlin.Double", hv8.c);

    @Override
    public final void b(k40 k40Var, Object obj) {
        double doubleValue = ((Number) obj).doubleValue();
        il1 il1Var = (il1) ((w41) k40Var.b).c;
        if (k40Var.a) {
            k40Var.k(String.valueOf(doubleValue));
        } else {
            il1Var.c(String.valueOf(doubleValue));
        }
        if (!Double.isInfinite(doubleValue) && !Double.isNaN(doubleValue)) {
            return;
        }
        Double valueOf = Double.valueOf(doubleValue);
        String il1Var2 = il1Var.toString();
        throw new IllegalArgumentException("Unexpected special floating-point value " + valueOf + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) m1f.b(-1, il1Var2)));
    }

    @Override
    public final Object c(ovf ovfVar) {
        ccc cccVar = (ccc) ovfVar.d;
        String k = cccVar.k();
        try {
            double parseDouble = Double.parseDouble(k);
            if (!Double.isInfinite(parseDouble) && !Double.isNaN(parseDouble)) {
                return Double.valueOf(parseDouble);
            }
            Double valueOf = Double.valueOf(parseDouble);
            ccc.m(cccVar, "Unexpected special floating-point value " + valueOf + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            ccc.m(cccVar, "Failed to parse type 'double' for input '" + k + '\'', 0, 6);
            throw null;
        }
    }

    @Override
    public final lha d() {
        return b;
    }
}
