package defpackage;

import java.util.HashMap;
public final class aa0 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e = new bxb();
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;

    public aa0(y74 y74Var, t74 t74Var, ylb ylbVar, int i, int i2, int i3, int i4) {
        this.a = y74Var;
        this.c = t74Var;
        this.d = ylbVar;
        this.f = ylbVar.a(y74Var.t, new wp3(this, (byte) 2));
        this.g = new yib(this, i);
        this.h = new zib(this, i2);
        this.i = new ajb(this, i3);
        this.j = new bjb(this, i4);
        l30 l30Var = new l30(this, (byte) 3);
        this.b = l30Var;
        y74Var.m.a(l30Var);
    }

    public final void a(String str, String str2) {
        HashMap hashMap = (HashMap) this.h;
        if (hashMap != null) {
            hashMap.put(str, str2);
        } else {
            rmb.g("Property \"autoMetadata\" has not been set");
        }
    }

    public final ba0 b() {
        String str;
        if (((String) this.a) == null) {
            str = " transportName";
        } else {
            str = "";
        }
        if (((r44) this.e) == null) {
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
            return new ba0((String) this.a, (Integer) this.c, (r44) this.e, ((Long) this.f).longValue(), ((Long) this.g).longValue(), (HashMap) this.h, (Integer) this.d, (String) this.b, (byte[]) this.i, (byte[]) this.j);
        }
        rmb.g("Missing required properties:".concat(str));
        return null;
    }
}
