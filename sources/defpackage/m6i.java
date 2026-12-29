package defpackage;
public abstract class m6i {
    public static final oia a(oia oiaVar, fm5 fm5Var) {
        oiaVar.getClass();
        fm5Var.getClass();
        if (vy5.a(oiaVar.e(), qia.b)) {
            xgh.a(oiaVar);
            return oiaVar;
        } else if (oiaVar.isInline()) {
            return a(oiaVar.i(0), fm5Var);
        } else {
            return oiaVar;
        }
    }

    public static final y4g b(n36 n36Var, oia oiaVar) {
        oiaVar.getClass();
        y0i e = oiaVar.e();
        if (e instanceof bt8) {
            return y4g.f;
        }
        if (vy5.a(e, ynb.c)) {
            return y4g.d;
        }
        if (vy5.a(e, ynb.d)) {
            oia a = a(oiaVar.i(0), n36Var.b);
            y0i e2 = a.e();
            if (!(e2 instanceof uw8) && !vy5.a(e2, qia.c)) {
                String a2 = a.a();
                y0i e3 = a.e();
                throw new IllegalArgumentException("Value of type '" + a2 + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + e3 + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
            }
            return y4g.e;
        }
        return y4g.c;
    }
}
