package defpackage;
public final class cs3 implements s16 {
    public static final cs3 a = new Object();
    public static final lt8 b = new lt8("kotlin.Double", kt8.c);

    @Override
    public final void b(f40 f40Var, Object obj) {
        double doubleValue = ((Number) obj).doubleValue();
        dl1 dl1Var = (dl1) ((r41) f40Var.b).c;
        if (f40Var.a) {
            f40Var.k(String.valueOf(doubleValue));
        } else {
            dl1Var.c(String.valueOf(doubleValue));
        }
        if (!Double.isInfinite(doubleValue) && !Double.isNaN(doubleValue)) {
            return;
        }
        Double valueOf = Double.valueOf(doubleValue);
        String dl1Var2 = dl1Var.toString();
        throw new IllegalArgumentException("Unexpected special floating-point value " + valueOf + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) cze.b(-1, dl1Var2)));
    }

    @Override
    public final Object c(ktf ktfVar) {
        v9c v9cVar = (v9c) ktfVar.d;
        String k = v9cVar.k();
        try {
            double parseDouble = Double.parseDouble(k);
            if (!Double.isInfinite(parseDouble) && !Double.isNaN(parseDouble)) {
                return Double.valueOf(parseDouble);
            }
            Double valueOf = Double.valueOf(parseDouble);
            v9c.m(v9cVar, "Unexpected special floating-point value " + valueOf + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            v9c.m(v9cVar, "Failed to parse type 'double' for input '" + k + '\'', 0, 6);
            throw null;
        }
    }

    @Override
    public final tfa d() {
        return b;
    }
}
