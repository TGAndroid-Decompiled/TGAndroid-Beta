package defpackage;
public abstract class ppf {
    public static final opa a(opa opaVar, e4g e4gVar) {
        opaVar.getClass();
        e4gVar.getClass();
        if (j36.a(opaVar.e(), qpa.b)) {
            sze.a(opaVar);
            return opaVar;
        } else if (opaVar.isInline()) {
            return a(opaVar.i(0), e4gVar);
        } else {
            return opaVar;
        }
    }

    public static final zod b(j86 j86Var, opa opaVar) {
        opaVar.getClass();
        skf e = opaVar.e();
        if (e instanceof ky8) {
            return zod.f;
        }
        if (j36.a(e, svb.c)) {
            return zod.d;
        }
        if (j36.a(e, svb.d)) {
            opa a = a(opaVar.i(0), j86Var.b);
            skf e2 = a.e();
            if (!(e2 instanceof g29) && !j36.a(e2, qpa.c)) {
                String a2 = a.a();
                skf e3 = a.e();
                throw new IllegalArgumentException("Value of type '" + a2 + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + e3 + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
            }
            return zod.e;
        }
        return zod.c;
    }
}
