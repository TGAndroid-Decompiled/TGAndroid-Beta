package defpackage;
public abstract class obh {
    public static final xqa a(xqa xqaVar, wph wphVar) {
        xqaVar.getClass();
        wphVar.getClass();
        if (i46.a(xqaVar.e(), zqa.b)) {
            ulg.a(xqaVar);
            return xqaVar;
        } else if (xqaVar.isInline()) {
            return a(xqaVar.i(0), wphVar);
        } else {
            return xqaVar;
        }
    }

    public static final taf b(j96 j96Var, xqa xqaVar) {
        xqaVar.getClass();
        q6h e = xqaVar.e();
        if (e instanceof tz8) {
            return taf.f;
        }
        if (i46.a(e, mxb.c)) {
            return taf.d;
        }
        if (i46.a(e, mxb.d)) {
            xqa a = a(xqaVar.i(0), j96Var.b);
            q6h e2 = a.e();
            if (!(e2 instanceof o39) && !i46.a(e2, zqa.c)) {
                String a2 = a.a();
                q6h e3 = a.e();
                throw new IllegalArgumentException("Value of type '" + a2 + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + e3 + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
            }
            return taf.e;
        }
        return taf.c;
    }
}
