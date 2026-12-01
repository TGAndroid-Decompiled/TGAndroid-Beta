package defpackage;

import java.util.HashMap;
public final class aa0 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e = new zwb();
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;

    public aa0(z74 z74Var, u74 u74Var, xlb xlbVar, int i, int i2, int i3, int i4) {
        this.a = z74Var;
        this.c = u74Var;
        this.d = xlbVar;
        this.f = xlbVar.a(z74Var.t, new xp3(this, (byte) 2));
        this.g = new xib(this, i);
        this.h = new yib(this, i2);
        this.i = new zib(this, i3);
        this.j = new ajb(this, i4);
        l30 l30Var = new l30(this, (byte) 3);
        this.b = l30Var;
        z74Var.m.a(l30Var);
    }

    public final void a(String str, String str2) {
        HashMap hashMap = (HashMap) this.h;
        if (hashMap != null) {
            hashMap.put(str, str2);
        } else {
            qmb.g("Property \"autoMetadata\" has not been set");
        }
    }

    public final ba0 b() {
        String str;
        if (((String) this.a) == null) {
            str = " transportName";
        } else {
            str = "";
        }
        if (((s44) this.e) == null) {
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
            return new ba0((String) this.a, (Integer) this.c, (s44) this.e, ((Long) this.f).longValue(), ((Long) this.g).longValue(), (HashMap) this.h, (Integer) this.d, (String) this.b, (byte[]) this.i, (byte[]) this.j);
        }
        qmb.g("Missing required properties:".concat(str));
        return null;
    }
}
