package defpackage;
public final class cr3 implements dz5 {
    public static final cr3 a = new Object();
    public static final cp8 b = new cp8("kotlin.Double", bp8.c);

    @Override
    public final void b(c40 c40Var, Object obj) {
        double doubleValue = ((Number) obj).doubleValue();
        wk1 wk1Var = (wk1) ((n41) c40Var.b).c;
        if (c40Var.a) {
            c40Var.k(String.valueOf(doubleValue));
        } else {
            wk1Var.c(String.valueOf(doubleValue));
        }
        if (!Double.isInfinite(doubleValue) && !Double.isNaN(doubleValue)) {
            return;
        }
        Double valueOf = Double.valueOf(doubleValue);
        String wk1Var2 = wk1Var.toString();
        throw new IllegalArgumentException("Unexpected special floating-point value " + valueOf + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) rte.b(-1, wk1Var2)));
    }

    @Override
    public final Object c(hof hofVar) {
        e5c e5cVar = (e5c) hofVar.d;
        String k = e5cVar.k();
        try {
            double parseDouble = Double.parseDouble(k);
            if (!Double.isInfinite(parseDouble) && !Double.isNaN(parseDouble)) {
                return Double.valueOf(parseDouble);
            }
            Double valueOf = Double.valueOf(parseDouble);
            e5c.m(e5cVar, "Unexpected special floating-point value " + valueOf + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            e5c.m(e5cVar, "Failed to parse type 'double' for input '" + k + '\'', 0, 6);
            throw null;
        }
    }

    @Override
    public final hba d() {
        return b;
    }
}
