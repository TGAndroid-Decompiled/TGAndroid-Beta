package defpackage;

import java.util.HashMap;
public final class kb0 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e = new rac();
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;

    public kb0(vc4 vc4Var, pc4 pc4Var, dzb dzbVar, int i, int i2, int i3, int i4) {
        this.a = vc4Var;
        this.c = pc4Var;
        this.d = dzbVar;
        this.f = dzbVar.a(vc4Var.t, new fu3(this, (byte) 2));
        this.g = new tvb(this, i);
        this.h = new uvb(this, i2);
        this.i = new vvb(this, i3);
        this.j = new wvb(this, i4);
        t40 t40Var = new t40(this, (byte) 3);
        this.b = t40Var;
        vc4Var.m.a(t40Var);
    }

    public final void a(String str, String str2) {
        HashMap hashMap = (HashMap) this.h;
        if (hashMap != null) {
            hashMap.put(str, str2);
        } else {
            wzb.b("Property \"autoMetadata\" has not been set");
        }
    }

    public final lb0 b() {
        String str;
        if (((String) this.a) == null) {
            str = " transportName";
        } else {
            str = "";
        }
        if (((d94) this.e) == null) {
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
            return new lb0((String) this.a, (Integer) this.c, (d94) this.e, ((Long) this.f).longValue(), ((Long) this.g).longValue(), (HashMap) this.h, (Integer) this.d, (String) this.b, (byte[]) this.i, (byte[]) this.j);
        }
        wzb.b("Missing required properties:".concat(str));
        return null;
    }
}
