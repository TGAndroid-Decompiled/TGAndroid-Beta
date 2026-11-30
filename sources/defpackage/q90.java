package defpackage;

import java.util.HashMap;
public final class q90 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e = new uvb();
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;

    public q90(d74 d74Var, y64 y64Var, skb skbVar, int i, int i2, int i3, int i4) {
        this.a = d74Var;
        this.c = y64Var;
        this.d = skbVar;
        this.f = skbVar.a(d74Var.t, new dp3(this, (byte) 2));
        this.g = new shb(this, i);
        this.h = new thb(this, i2);
        this.i = new uhb(this, i3);
        this.j = new vhb(this, i4);
        b30 b30Var = new b30(this, (byte) 3);
        this.b = b30Var;
        d74Var.m.a(b30Var);
    }

    public final void a(String str, String str2) {
        HashMap hashMap = (HashMap) this.h;
        if (hashMap != null) {
            hashMap.put(str, str2);
        } else {
            llb.g("Property \"autoMetadata\" has not been set");
        }
    }

    public final r90 b() {
        String str;
        if (((String) this.a) == null) {
            str = " transportName";
        } else {
            str = "";
        }
        if (((v34) this.e) == null) {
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
            return new r90((String) this.a, (Integer) this.c, (v34) this.e, ((Long) this.f).longValue(), ((Long) this.g).longValue(), (HashMap) this.h, (Integer) this.d, (String) this.b, (byte[]) this.i, (byte[]) this.j);
        }
        llb.g("Missing required properties:".concat(str));
        return null;
    }
}
