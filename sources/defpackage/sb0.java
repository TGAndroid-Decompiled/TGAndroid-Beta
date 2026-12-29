package defpackage;

import java.util.HashMap;
public final class sb0 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e = new aqe();
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;

    public sb0(fa4 fa4Var, z94 z94Var, irb irbVar, int i, int i2, int i3, int i4) {
        this.a = fa4Var;
        this.c = z94Var;
        this.d = irbVar;
        this.f = irbVar.a(fa4Var.t, new gs3(this, (byte) 2));
        this.g = new znb(this, i);
        this.h = new aob(this, i2);
        this.i = new bob(this, i3);
        this.j = new cob(this, i4);
        c50 c50Var = new c50(this, (byte) 3);
        this.b = c50Var;
        fa4Var.m.a(c50Var);
    }

    public final void a(String str, String str2) {
        HashMap hashMap = (HashMap) this.h;
        if (hashMap != null) {
            hashMap.put(str, str2);
        } else {
            rfe.b("Property \"autoMetadata\" has not been set");
        }
    }

    public final tb0 b() {
        String str;
        if (((String) this.a) == null) {
            str = " transportName";
        } else {
            str = "";
        }
        if (((p64) this.e) == null) {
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
            return new tb0((String) this.a, (Integer) this.c, (p64) this.e, ((Long) this.f).longValue(), ((Long) this.g).longValue(), (HashMap) this.h, (Integer) this.d, (String) this.b, (byte[]) this.i, (byte[]) this.j);
        }
        rfe.b("Missing required properties:".concat(str));
        return null;
    }
}
