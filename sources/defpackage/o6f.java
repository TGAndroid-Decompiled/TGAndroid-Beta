package defpackage;
public abstract class o6f {
    public static final hba a(hba hbaVar, bnf bnfVar) {
        hbaVar.getClass();
        bnfVar.getClass();
        if (pt5.a(hbaVar.e(), jba.b)) {
            d2e.a(hbaVar);
            return hbaVar;
        } else if (hbaVar.isInline()) {
            return a(hbaVar.i(0), bnfVar);
        } else {
            return hbaVar;
        }
    }

    public static final u6d b(my5 my5Var, hba hbaVar) {
        hbaVar.getClass();
        y1f e = hbaVar.e();
        if (e instanceof hl8) {
            return u6d.f;
        }
        if (pt5.a(e, ugb.c)) {
            return u6d.d;
        }
        if (pt5.a(e, ugb.d)) {
            hba a = a(hbaVar.i(0), my5Var.b);
            y1f e2 = a.e();
            if (!(e2 instanceof bp8) && !pt5.a(e2, jba.c)) {
                String a2 = a.a();
                y1f e3 = a.e();
                throw new IllegalArgumentException("Value of type '" + a2 + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + e3 + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
            }
            return u6d.e;
        }
        return u6d.c;
    }
}
