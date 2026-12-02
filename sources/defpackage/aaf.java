package defpackage;
public abstract class aaf {
    public static final bea a(bea beaVar, kqf kqfVar) {
        beaVar.getClass();
        kqfVar.getClass();
        if (pv5.a(beaVar.e(), dea.b)) {
            zae.a(beaVar);
            return beaVar;
        } else if (beaVar.isInline()) {
            return a(beaVar.i(0), kqfVar);
        } else {
            return beaVar;
        }
    }

    public static final dad b(m06 m06Var, bea beaVar) {
        beaVar.getClass();
        i5f e = beaVar.e();
        if (e instanceof co8) {
            return dad.f;
        }
        if (pv5.a(e, qjb.c)) {
            return dad.d;
        }
        if (pv5.a(e, qjb.d)) {
            bea a = a(beaVar.i(0), m06Var.b);
            i5f e2 = a.e();
            if (!(e2 instanceof ur8) && !pv5.a(e2, dea.c)) {
                String a2 = a.a();
                i5f e3 = a.e();
                throw new IllegalArgumentException("Value of type '" + a2 + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + e3 + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
            }
            return dad.e;
        }
        return dad.c;
    }
}
