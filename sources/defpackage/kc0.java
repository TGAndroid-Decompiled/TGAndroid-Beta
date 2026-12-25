package defpackage;

import java.util.HashMap;
public final class kc0 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e = new ibc();
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;

    public kc0(yd4 yd4Var, sd4 sd4Var, yzb yzbVar, int i, int i2, int i3, int i4) {
        this.a = yd4Var;
        this.c = sd4Var;
        this.d = yzbVar;
        this.f = yzbVar.a(yd4Var.t, new kv3(this, (byte) 2));
        this.g = new wwb(this, i);
        this.h = new xwb(this, i2);
        this.i = new ywb(this, i3);
        this.j = new zwb(this, i4);
        t50 t50Var = new t50(this, (byte) 3);
        this.b = t50Var;
        yd4Var.m.a(t50Var);
    }

    public final void a(String str, String str2) {
        HashMap hashMap = (HashMap) this.h;
        if (hashMap != null) {
            hashMap.put(str, str2);
        } else {
            qac.g("Property \"autoMetadata\" has not been set");
        }
    }

    public final lc0 b() {
        String str;
        if (((String) this.a) == null) {
            str = " transportName";
        } else {
            str = "";
        }
        if (((ia4) this.e) == null) {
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
            return new lc0((String) this.a, (Integer) this.c, (ia4) this.e, ((Long) this.f).longValue(), ((Long) this.g).longValue(), (HashMap) this.h, (Integer) this.d, (String) this.b, (byte[]) this.i, (byte[]) this.j);
        }
        qac.g("Missing required properties:".concat(str));
        return null;
    }
}
