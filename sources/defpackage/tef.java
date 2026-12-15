package defpackage;
public abstract class tef {
    public static final rha a(rha rhaVar, wuf wufVar) {
        rhaVar.getClass();
        wufVar.getClass();
        if (gy5.a(rhaVar.e(), tha.b)) {
            qoe.a(rhaVar);
            return rhaVar;
        } else if (rhaVar.isInline()) {
            return a(rhaVar.i(0), wufVar);
        } else {
            return rhaVar;
        }
    }

    public static final oed b(f36 f36Var, rha rhaVar) {
        rhaVar.getClass();
        baf e = rhaVar.e();
        if (e instanceof tr8) {
            return oed.f;
        }
        if (gy5.a(e, aob.c)) {
            return oed.d;
        }
        if (gy5.a(e, aob.d)) {
            rha a = a(rhaVar.i(0), f36Var.b);
            baf e2 = a.e();
            if (!(e2 instanceof nv8) && !gy5.a(e2, tha.c)) {
                String a2 = a.a();
                baf e3 = a.e();
                throw new IllegalArgumentException("Value of type '" + a2 + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + e3 + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
            }
            return oed.e;
        }
        return oed.c;
    }
}
