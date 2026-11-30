package defpackage;
public abstract class c6f {
    public static final bba a(bba bbaVar, pmf pmfVar) {
        bbaVar.getClass();
        pmfVar.getClass();
        if (us5.a(bbaVar.e(), dba.b)) {
            k1e.a(bbaVar);
            return bbaVar;
        } else if (bbaVar.isInline()) {
            return a(bbaVar.i(0), pmfVar);
        } else {
            return bbaVar;
        }
    }

    public static final h6d b(rx5 rx5Var, bba bbaVar) {
        bbaVar.getClass();
        m1f e = bbaVar.e();
        if (e instanceof xk8) {
            return h6d.f;
        }
        if (us5.a(e, kgb.c)) {
            return h6d.d;
        }
        if (us5.a(e, kgb.d)) {
            bba a = a(bbaVar.i(0), rx5Var.b);
            m1f e2 = a.e();
            if (!(e2 instanceof so8) && !us5.a(e2, dba.c)) {
                String a2 = a.a();
                m1f e3 = a.e();
                throw new IllegalArgumentException("Value of type '" + a2 + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + e3 + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
            }
            return h6d.e;
        }
        return h6d.c;
    }
}
