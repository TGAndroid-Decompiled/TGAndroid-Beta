package defpackage;
public abstract class ucf {
    public static final oga a(oga ogaVar, xsf xsfVar) {
        ogaVar.getClass();
        xsfVar.getClass();
        if (hx5.a(ogaVar.e(), qga.b)) {
            mde.a(ogaVar);
            return ogaVar;
        } else if (ogaVar.isInline()) {
            return a(ogaVar.i(0), xsfVar);
        } else {
            return ogaVar;
        }
    }

    public static final qcd b(g26 g26Var, oga ogaVar) {
        ogaVar.getClass();
        b8f e = ogaVar.e();
        if (e instanceof xq8) {
            return qcd.f;
        }
        if (hx5.a(e, hmb.c)) {
            return qcd.d;
        }
        if (hx5.a(e, hmb.d)) {
            oga a = a(ogaVar.i(0), g26Var.b);
            b8f e2 = a.e();
            if (!(e2 instanceof qu8) && !hx5.a(e2, qga.c)) {
                String a2 = a.a();
                b8f e3 = a.e();
                throw new IllegalArgumentException("Value of type '" + a2 + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + e3 + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
            }
            return qcd.e;
        }
        return qcd.c;
    }
}
