package defpackage;
public abstract class ref {
    public static final pha a(pha phaVar, uuf uufVar) {
        phaVar.getClass();
        uufVar.getClass();
        if (ey5.a(phaVar.e(), rha.b)) {
            ooe.a(phaVar);
            return phaVar;
        } else if (phaVar.isInline()) {
            return a(phaVar.i(0), uufVar);
        } else {
            return phaVar;
        }
    }

    public static final med b(d36 d36Var, pha phaVar) {
        phaVar.getClass();
        z9f e = phaVar.e();
        if (e instanceof rr8) {
            return med.f;
        }
        if (ey5.a(e, ynb.c)) {
            return med.d;
        }
        if (ey5.a(e, ynb.d)) {
            pha a = a(phaVar.i(0), d36Var.b);
            z9f e2 = a.e();
            if (!(e2 instanceof lv8) && !ey5.a(e2, rha.c)) {
                String a2 = a.a();
                z9f e3 = a.e();
                throw new IllegalArgumentException("Value of type '" + a2 + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + e3 + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
            }
            return med.e;
        }
        return med.c;
    }
}
