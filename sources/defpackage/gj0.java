package defpackage;
public final class gj0 {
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
        hjd hjdVar;
        int i = this.a;
        int i2 = xod.a;
        qqd qqdVar = hjd.c;
        Integer valueOf = Integer.valueOf(i);
        if (!qqdVar.containsKey(valueOf)) {
            hjdVar = hjd.RESPONSE_CODE_UNSPECIFIED;
        } else {
            hjdVar = (hjd) qqdVar.get(valueOf);
        }
        return te4.q("Response Code: ", hjdVar.toString(), ", Debug Message: ", this.c);
    }
}
