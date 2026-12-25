package defpackage;
public abstract class vqf {
    public static final fqa a(fqa fqaVar, h5g h5gVar) {
        fqaVar.getClass();
        h5gVar.getClass();
        if (n46.a(fqaVar.e(), hqa.b)) {
            f1f.a(fqaVar);
            return fqaVar;
        } else if (fqaVar.isInline()) {
            return a(fqaVar.i(0), h5gVar);
        } else {
            return fqaVar;
        }
    }

    public static final fqd b(o96 o96Var, fqa fqaVar) {
        fqaVar.getClass();
        xlf e = fqaVar.e();
        if (e instanceof yy8) {
            return fqd.f;
        }
        if (n46.a(e, vwb.c)) {
            return fqd.d;
        }
        if (n46.a(e, vwb.d)) {
            fqa a = a(fqaVar.i(0), o96Var.b);
            xlf e2 = a.e();
            if (!(e2 instanceof t29) && !n46.a(e2, hqa.c)) {
                String a2 = a.a();
                xlf e3 = a.e();
                throw new IllegalArgumentException("Value of type '" + a2 + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + e3 + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
            }
            return fqd.e;
        }
        return fqd.c;
    }
}
