package defpackage;

import java.util.HashMap;
public final class oa0 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e = new kzb();
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;

    public oa0(t84 t84Var, o84 o84Var, eob eobVar, int i, int i2, int i3, int i4) {
        this.a = t84Var;
        this.c = o84Var;
        this.d = eobVar;
        this.f = eobVar.a(t84Var.t, new sq3(this, (byte) 2));
        this.g = new elb(this, i);
        this.h = new flb(this, i2);
        this.i = new glb(this, i3);
        this.j = new hlb(this, i4);
        z30 z30Var = new z30(this, (byte) 3);
        this.b = z30Var;
        t84Var.m.a(z30Var);
    }

    public final void a(String str, String str2) {
        HashMap hashMap = (HashMap) this.h;
        if (hashMap != null) {
            hashMap.put(str, str2);
        } else {
            xob.c("Property \"autoMetadata\" has not been set");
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
        xob.c("Missing required properties:".concat(str));
        return null;
    }
}
