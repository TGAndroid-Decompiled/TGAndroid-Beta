package defpackage;
public abstract class csf {
    public static final fra a(fra fraVar, q6g q6gVar) {
        fraVar.getClass();
        q6gVar.getClass();
        if (q46.a(fraVar.e(), hra.b)) {
            g2f.a(fraVar);
            return fraVar;
        } else if (fraVar.isInline()) {
            return a(fraVar.i(0), q6gVar);
        } else {
            return fraVar;
        }
    }

    public static final ord b(r96 r96Var, fra fraVar) {
        fraVar.getClass();
        fnf e = fraVar.e();
        if (e instanceof xz8) {
            return ord.f;
        }
        if (q46.a(e, txb.c)) {
            return ord.d;
        }
        if (q46.a(e, txb.d)) {
            fra a = a(fraVar.i(0), r96Var.b);
            fnf e2 = a.e();
            if (!(e2 instanceof t39) && !q46.a(e2, hra.c)) {
                String a2 = a.a();
                fnf e3 = a.e();
                throw new IllegalArgumentException("Value of type '" + a2 + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + e3 + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
            }
            return ord.e;
        }
        return ord.c;
    }
}
