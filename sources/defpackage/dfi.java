package defpackage;
public abstract class dfi {
    public static final hca a(hca hcaVar, ojh ojhVar) {
        hcaVar.getClass();
        ojhVar.getClass();
        if (lv5.a(hcaVar.e(), jca.b)) {
            dqh.a(hcaVar);
            return hcaVar;
        } else if (hcaVar.isInline()) {
            return a(hcaVar.i(0), ojhVar);
        } else {
            return hcaVar;
        }
    }

    public static final ncg b(c06 c06Var, hca hcaVar) {
        hcaVar.getClass();
        z8i e = hcaVar.e();
        if (e instanceof eo8) {
            return ncg.f;
        }
        if (lv5.a(e, pgb.c)) {
            return ncg.d;
        }
        if (lv5.a(e, pgb.d)) {
            hca a = a(hcaVar.i(0), c06Var.b);
            z8i e2 = a.e();
            if (!(e2 instanceof vr8) && !lv5.a(e2, jca.c)) {
                String a2 = a.a();
                z8i e3 = a.e();
                throw new IllegalArgumentException("Value of type '" + a2 + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + e3 + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
            }
            return ncg.e;
        }
        return ncg.c;
    }
}
