package defpackage;

import java.util.HashMap;
public final class sb0 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e = new zme();
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;

    public sb0(ea4 ea4Var, y94 y94Var, apb apbVar, int i, int i2, int i3, int i4) {
        this.a = ea4Var;
        this.c = y94Var;
        this.d = apbVar;
        this.f = apbVar.a(ea4Var.t, new fs3(this, (byte) 2));
        this.g = new zlb(this, i);
        this.h = new amb(this, i2);
        this.i = new bmb(this, i3);
        this.j = new cmb(this, i4);
        c50 c50Var = new c50(this, (byte) 3);
        this.b = c50Var;
        ea4Var.m.a(c50Var);
    }

    public final void a(String str, String str2) {
        HashMap hashMap = (HashMap) this.h;
        if (hashMap != null) {
            hashMap.put(str, str2);
        } else {
            vce.b("Property \"autoMetadata\" has not been set");
        }
    }

    public final tb0 b() {
        String str;
        if (((String) this.a) == null) {
            str = " transportName";
        } else {
            str = "";
        }
        if (((o64) this.e) == null) {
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
            return new tb0((String) this.a, (Integer) this.c, (o64) this.e, ((Long) this.f).longValue(), ((Long) this.g).longValue(), (HashMap) this.h, (Integer) this.d, (String) this.b, (byte[]) this.i, (byte[]) this.j);
        }
        vce.b("Missing required properties:".concat(str));
        return null;
    }
}
