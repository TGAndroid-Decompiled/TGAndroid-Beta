package defpackage;
public abstract class tbf {
    public static final ifa a(ifa ifaVar, yrf yrfVar) {
        ifaVar.getClass();
        yrfVar.getClass();
        if (yv5.a(ifaVar.e(), kfa.b)) {
            oce.a(ifaVar);
            return ifaVar;
        } else if (ifaVar.isInline()) {
            return a(ifaVar.i(0), yrfVar);
        } else {
            return ifaVar;
        }
    }

    public static final rbd b(w06 w06Var, ifa ifaVar) {
        ifaVar.getClass();
        c7f e = ifaVar.e();
        if (e instanceof kp8) {
            return rbd.f;
        }
        if (yv5.a(e, dlb.c)) {
            return rbd.d;
        }
        if (yv5.a(e, dlb.d)) {
            ifa a = a(ifaVar.i(0), w06Var.b);
            c7f e2 = a.e();
            if (!(e2 instanceof et8) && !yv5.a(e2, kfa.c)) {
                String a2 = a.a();
                c7f e3 = a.e();
                throw new IllegalArgumentException("Value of type '" + a2 + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + e3 + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
            }
            return rbd.e;
        }
        return rbd.c;
    }
}
