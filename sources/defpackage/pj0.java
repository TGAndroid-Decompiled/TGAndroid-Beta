package defpackage;
public final class pj0 {
    public int a;
    public int b;
    public String c;

    public static h1 a() {
        ?? obj = new Object();
        obj.b = 0;
        obj.c = "";
        return obj;
    }

    public final String toString() {
        lud ludVar;
        int i = this.a;
        int i2 = d0e.a;
        w1e w1eVar = lud.c;
        Integer valueOf = Integer.valueOf(i);
        if (!w1eVar.containsKey(valueOf)) {
            ludVar = lud.RESPONSE_CODE_UNSPECIFIED;
        } else {
            ludVar = (lud) w1eVar.get(valueOf);
        }
        return ho4.q("Response Code: ", ludVar.toString(), ", Debug Message: ", this.c);
    }
}
