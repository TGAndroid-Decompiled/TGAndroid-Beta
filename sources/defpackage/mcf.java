package defpackage;
public abstract class mcf {
    public static final gga a(gga ggaVar, psf psfVar) {
        ggaVar.getClass();
        psfVar.getClass();
        if (fx5.a(ggaVar.e(), iga.b)) {
            fde.a(ggaVar);
            return ggaVar;
        } else if (ggaVar.isInline()) {
            return a(ggaVar.i(0), psfVar);
        } else {
            return ggaVar;
        }
    }

    public static final icd b(e26 e26Var, gga ggaVar) {
        ggaVar.getClass();
        s7f e = ggaVar.e();
        if (e instanceof nq8) {
            return icd.f;
        }
        if (fx5.a(e, cmb.c)) {
            return icd.d;
        }
        if (fx5.a(e, cmb.d)) {
            gga a = a(ggaVar.i(0), e26Var.b);
            s7f e2 = a.e();
            if (!(e2 instanceof hu8) && !fx5.a(e2, iga.c)) {
                String a2 = a.a();
                s7f e3 = a.e();
                throw new IllegalArgumentException("Value of type '" + a2 + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + e3 + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
            }
            return icd.e;
        }
        return icd.c;
    }
}
