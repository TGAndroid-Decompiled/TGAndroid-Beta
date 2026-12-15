package defpackage;
public abstract class pef {
    public static final oha a(oha ohaVar, suf sufVar) {
        ohaVar.getClass();
        sufVar.getClass();
        if (dy5.a(ohaVar.e(), qha.b)) {
            moe.a(ohaVar);
            return ohaVar;
        } else if (ohaVar.isInline()) {
            return a(ohaVar.i(0), sufVar);
        } else {
            return ohaVar;
        }
    }

    public static final ked b(c36 c36Var, oha ohaVar) {
        ohaVar.getClass();
        x9f e = ohaVar.e();
        if (e instanceof qr8) {
            return ked.f;
        }
        if (dy5.a(e, vnb.c)) {
            return ked.d;
        }
        if (dy5.a(e, vnb.d)) {
            oha a = a(ohaVar.i(0), c36Var.b);
            x9f e2 = a.e();
            if (!(e2 instanceof kv8) && !dy5.a(e2, qha.c)) {
                String a2 = a.a();
                x9f e3 = a.e();
                throw new IllegalArgumentException("Value of type '" + a2 + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + e3 + "'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
            }
            return ked.e;
        }
        return ked.c;
    }
}
