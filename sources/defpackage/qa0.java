package defpackage;

import java.util.HashMap;
public final class qa0 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e = new zub();
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;

    public qa0(v74 v74Var, q74 q74Var, vjb vjbVar, int i, int i2, int i3, int i4) {
        this.a = v74Var;
        this.c = q74Var;
        this.d = vjbVar;
        this.f = vjbVar.a(v74Var.t, new xp3(this, (byte) 2));
        this.g = new vgb(this, i);
        this.h = new wgb(this, i2);
        this.i = new xgb(this, i3);
        this.j = new ygb(this, i4);
        b40 b40Var = new b40(this, (byte) 3);
        this.b = b40Var;
        v74Var.m.a(b40Var);
    }

    public final void a(String str, String str2) {
        HashMap hashMap = (HashMap) this.h;
        if (hashMap != null) {
            hashMap.put(str, str2);
        } else {
            okb.g("Property \"autoMetadata\" has not been set");
        }
    }

    public final ra0 b() {
        String str;
        if (((String) this.a) == null) {
            str = " transportName";
        } else {
            str = "";
        }
        if (((o44) this.e) == null) {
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
            return new ra0((String) this.a, (Integer) this.c, (o44) this.e, ((Long) this.f).longValue(), ((Long) this.g).longValue(), (HashMap) this.h, (Integer) this.d, (String) this.b, (byte[]) this.i, (byte[]) this.j);
        }
        okb.g("Missing required properties:".concat(str));
        return null;
    }
}
