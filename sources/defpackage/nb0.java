package defpackage;

import java.util.HashMap;
public final class nb0 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e = new wye();
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;

    public nb0(e84 e84Var, y74 y74Var, xjb xjbVar, int i, int i2, int i3, int i4) {
        this.a = e84Var;
        this.c = y74Var;
        this.d = xjbVar;
        this.f = xjbVar.a(e84Var.t, new qq3(this, (byte) 2));
        this.g = new qgb(this, i);
        this.h = new oc(this, i2);
        this.i = new rgb(this, i3);
        this.j = new sgb(this, i4);
        x40 x40Var = new x40(this, (byte) 3);
        this.b = x40Var;
        e84Var.m.a(x40Var);
    }

    public final void a(String str, String str2) {
        HashMap hashMap = (HashMap) this.h;
        if (hashMap != null) {
            hashMap.put(str, str2);
        } else {
            une.b("Property \"autoMetadata\" has not been set");
        }
    }

    public final ob0 b() {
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
            return new ob0((String) this.a, (Integer) this.c, (r44) this.e, ((Long) this.f).longValue(), ((Long) this.g).longValue(), (HashMap) this.h, (Integer) this.d, (String) this.b, (byte[]) this.i, (byte[]) this.j);
        }
        une.b("Missing required properties:".concat(str));
        return null;
    }
}
