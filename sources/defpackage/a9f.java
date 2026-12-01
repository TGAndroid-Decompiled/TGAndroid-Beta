package defpackage;
public abstract class a9f {
    public static final mda a(mda mdaVar, kpf kpfVar) {
        mdaVar.getClass();
        kpfVar.getClass();
        if (uu5.a(mdaVar.e(), oda.b)) {
            aae.a(mdaVar);
            return mdaVar;
        } else if (mdaVar.isInline()) {
            return a(mdaVar.i(0), kpfVar);
        } else {
            return mdaVar;
        }
    }

    public static final e9d b(rz5 rz5Var, mda mdaVar) {
        mdaVar.getClass();
        k4f e = mdaVar.e();
        if (e instanceof nn8) {
            return e9d.f;
        }
        if (uu5.a(e, xib.c)) {
            return e9d.d;
        }
        if (uu5.a(e, xib.d)) {
            mda a = a(mdaVar.i(0), rz5Var.b);
            k4f e2 = a.e();
            if (!(e2 instanceof fr8) && !uu5.a(e2, oda.c)) {
                String a2 = a.a();
                k4f e3 = a.e();
                throw new IllegalArgumentException("Value of type '" + a2 + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + e3 + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
            }
            return e9d.e;
        }
        return e9d.c;
    }
}
