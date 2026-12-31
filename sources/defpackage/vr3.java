package defpackage;
public final class vr3 implements t06 {
    public static final vr3 a = new Object();
    public static final wr8 b = new wr8("kotlin.Double", vr8.c);

    @Override
    public final void b(y40 y40Var, Object obj) {
        double doubleValue = ((Number) obj).doubleValue();
        tk1 tk1Var = (tk1) ((t41) y40Var.b).c;
        if (y40Var.a) {
            y40Var.k(String.valueOf(doubleValue));
        } else {
            tk1Var.c(String.valueOf(doubleValue));
        }
        if (!Double.isInfinite(doubleValue) && !Double.isNaN(doubleValue)) {
            return;
        }
        Double valueOf = Double.valueOf(doubleValue);
        String tk1Var2 = tk1Var.toString();
        throw new IllegalArgumentException("Unexpected special floating-point value " + valueOf + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: " + ((Object) v1i.b(-1, tk1Var2)));
    }

    @Override
    public final Object c(nti ntiVar) {
        mo6 mo6Var = (mo6) ntiVar.d;
        String l = mo6Var.l();
        try {
            double parseDouble = Double.parseDouble(l);
            if (!Double.isInfinite(parseDouble) && !Double.isNaN(parseDouble)) {
                return Double.valueOf(parseDouble);
            }
            Double valueOf = Double.valueOf(parseDouble);
            mo6.o(mo6Var, "Unexpected special floating-point value " + valueOf + ". By default, non-finite floating point values are prohibited because they do not conform JSON specification", 0, 2);
            throw null;
        } catch (IllegalArgumentException unused) {
            mo6.o(mo6Var, "Failed to parse type 'double' for input '" + l + '\'', 0, 6);
            throw null;
        }
    }

    @Override
    public final hca d() {
        return b;
    }
}
