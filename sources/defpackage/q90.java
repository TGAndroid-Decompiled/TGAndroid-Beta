package defpackage;

import java.util.HashMap;
public final class q90 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e = new nub();
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;

    public q90(b74 b74Var, w64 w64Var, ljb ljbVar, int i, int i2, int i3, int i4) {
        this.a = b74Var;
        this.c = w64Var;
        this.d = ljbVar;
        this.f = ljbVar.a(b74Var.t, new ap3(this, (byte) 2));
        this.g = new lgb(this, i);
        this.h = new mgb(this, i2);
        this.i = new ngb(this, i3);
        this.j = new ogb(this, i4);
        b30 b30Var = new b30(this, (byte) 3);
        this.b = b30Var;
        b74Var.m.a(b30Var);
    }

    public final void a(String str, String str2) {
        HashMap hashMap = (HashMap) this.h;
        if (hashMap != null) {
            hashMap.put(str, str2);
        } else {
            wtb.i("Property \"autoMetadata\" has not been set");
        }
    }

    public final r90 b() {
        String str;
        if (((String) this.a) == null) {
            str = " transportName";
        } else {
            str = "";
        }
        if (((s34) this.e) == null) {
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
            return new r90((String) this.a, (Integer) this.c, (s34) this.e, ((Long) this.f).longValue(), ((Long) this.g).longValue(), (HashMap) this.h, (Integer) this.d, (String) this.b, (byte[]) this.i, (byte[]) this.j);
        }
        wtb.i("Missing required properties:".concat(str));
        return null;
    }
}
