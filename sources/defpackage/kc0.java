package defpackage;

import java.util.HashMap;
public final class kc0 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e = new tcc();
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;

    public kc0(ae4 ae4Var, ud4 ud4Var, f1c f1cVar, int i, int i2, int i3, int i4) {
        this.a = ae4Var;
        this.c = ud4Var;
        this.d = f1cVar;
        this.f = f1cVar.a(ae4Var.t, new mv3(this, (byte) 2));
        this.g = new uxb(this, i);
        this.h = new vxb(this, i2);
        this.i = new wxb(this, i3);
        this.j = new xxb(this, i4);
        t50 t50Var = new t50(this, (byte) 3);
        this.b = t50Var;
        ae4Var.m.a(t50Var);
    }

    public final void a(String str, String str2) {
        HashMap hashMap = (HashMap) this.h;
        if (hashMap != null) {
            hashMap.put(str, str2);
        } else {
            w5c.h("Property \"autoMetadata\" has not been set");
        }
    }

    public final lc0 b() {
        String str;
        if (((String) this.a) == null) {
            str = " transportName";
        } else {
            str = "";
        }
        if (((ka4) this.e) == null) {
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
            return new lc0((String) this.a, (Integer) this.c, (ka4) this.e, ((Long) this.f).longValue(), ((Long) this.g).longValue(), (HashMap) this.h, (Integer) this.d, (String) this.b, (byte[]) this.i, (byte[]) this.j);
        }
        w5c.h("Missing required properties:".concat(str));
        return null;
    }
}
