package defpackage;

import java.util.HashMap;
public final class oa0 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e = new txb();
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;

    public oa0(u84 u84Var, p84 p84Var, rmb rmbVar, int i, int i2, int i3, int i4) {
        this.a = u84Var;
        this.c = p84Var;
        this.d = rmbVar;
        this.f = rmbVar.a(u84Var.t, new sq3(this, (byte) 2));
        this.g = new rjb(this, i);
        this.h = new sjb(this, i2);
        this.i = new tjb(this, i3);
        this.j = new ujb(this, i4);
        z30 z30Var = new z30(this, (byte) 3);
        this.b = z30Var;
        u84Var.m.a(z30Var);
    }

    public final void a(String str, String str2) {
        HashMap hashMap = (HashMap) this.h;
        if (hashMap != null) {
            hashMap.put(str, str2);
        } else {
            knb.g("Property \"autoMetadata\" has not been set");
        }
    }

    public final pa0 b() {
        String str;
        if (((String) this.a) == null) {
            str = " transportName";
        } else {
            str = "";
        }
        if (((n54) this.e) == null) {
            str = str.concat(" encodedPayload");
        }
        if (((Long) this.f) == null) {
            str = str.concat(" eventMillis");
        }
        if (((Long) this.g) == null) {
            str = str.concat(" uptimeMillis");
        }
        if (((HashMap) this.h) == null) {
            str = str.concat(" autoMetadata");
        }
        if (str.isEmpty()) {
            return new pa0((String) this.a, (Integer) this.c, (n54) this.e, ((Long) this.f).longValue(), ((Long) this.g).longValue(), (HashMap) this.h, (Integer) this.d, (String) this.b, (byte[]) this.i, (byte[]) this.j);
        }
        knb.g("Missing required properties:".concat(str));
        return null;
    }
}
