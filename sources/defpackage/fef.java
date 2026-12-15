package defpackage;
public abstract class fef {
    public static final lha a(lha lhaVar, iuf iufVar) {
        lhaVar.getClass();
        iufVar.getClass();
        if (by5.a(lhaVar.e(), nha.b)) {
            coe.a(lhaVar);
            return lhaVar;
        } else if (lhaVar.isInline()) {
            return a(lhaVar.i(0), iufVar);
        } else {
            return lhaVar;
        }
    }

    public static final bed b(a36 a36Var, lha lhaVar) {
        lhaVar.getClass();
        n9f e = lhaVar.e();
        if (e instanceof nr8) {
            return bed.f;
        }
        if (by5.a(e, onb.c)) {
            return bed.d;
        }
        if (by5.a(e, onb.d)) {
            lha a = a(lhaVar.i(0), a36Var.b);
            n9f e2 = a.e();
            if (!(e2 instanceof hv8) && !by5.a(e2, nha.c)) {
                String a2 = a.a();
                n9f e3 = a.e();
                throw new IllegalArgumentException("Value of type '" + a2 + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + e3 + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
            }
            return bed.e;
        }
        return bed.c;
    }
}
