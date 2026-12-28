package defpackage;
public abstract class u2i {
    public static final uga a(uga ugaVar, dm5 dm5Var) {
        ugaVar.getClass();
        dm5Var.getClass();
        if (uy5.a(ugaVar.e(), wga.b)) {
            idh.a(ugaVar);
            return ugaVar;
        } else if (ugaVar.isInline()) {
            return a(ugaVar.i(0), dm5Var);
        } else {
            return ugaVar;
        }
    }

    public static final d1g b(m36 m36Var, uga ugaVar) {
        ugaVar.getClass();
        gxh e = ugaVar.e();
        if (e instanceof jr8) {
            return d1g.f;
        }
        if (uy5.a(e, ylb.c)) {
            return d1g.d;
        }
        if (uy5.a(e, ylb.d)) {
            uga a = a(ugaVar.i(0), m36Var.b);
            gxh e2 = a.e();
            if (!(e2 instanceof bv8) && !uy5.a(e2, wga.c)) {
                String a2 = a.a();
                gxh e3 = a.e();
                throw new IllegalArgumentException("Value of type '" + a2 + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + e3 + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
            }
            return d1g.e;
        }
        return d1g.c;
    }
}
