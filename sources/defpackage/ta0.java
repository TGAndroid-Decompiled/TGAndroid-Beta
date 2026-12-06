package defpackage;

import java.util.HashMap;
public final class ta0 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e = new rzb();
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;

    public ta0(x84 x84Var, s84 s84Var, mob mobVar, int i, int i2, int i3, int i4) {
        this.a = x84Var;
        this.c = s84Var;
        this.d = mobVar;
        this.f = mobVar.a(x84Var.t, new xq3(this, (byte) 2));
        this.g = new mlb(this, i);
        this.h = new nlb(this, i2);
        this.i = new olb(this, i3);
        this.j = new plb(this, i4);
        e40 e40Var = new e40(this, (byte) 3);
        this.b = e40Var;
        x84Var.m.a(e40Var);
    }

    public final void a(String str, String str2) {
        HashMap hashMap = (HashMap) this.h;
        if (hashMap != null) {
            hashMap.put(str, str2);
        } else {
            fpb.c("Property \"autoMetadata\" has not been set");
        }
    }

    public final ua0 b() {
        String str;
        if (((String) this.a) == null) {
            str = " transportName";
        } else {
            str = "";
        }
        if (((r54) this.e) == null) {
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
            return new ua0((String) this.a, (Integer) this.c, (r54) this.e, ((Long) this.f).longValue(), ((Long) this.g).longValue(), (HashMap) this.h, (Integer) this.d, (String) this.b, (byte[]) this.i, (byte[]) this.j);
        }
        fpb.c("Missing required properties:".concat(str));
        return null;
    }
}
