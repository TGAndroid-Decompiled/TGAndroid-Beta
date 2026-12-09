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
        epd epdVar;
        int i = this.a;
        int i2 = tud.a;
        nwd nwdVar = epd.c;
        Integer valueOf = Integer.valueOf(i);
        if (!nwdVar.containsKey(valueOf)) {
            epdVar = epd.RESPONSE_CODE_UNSPECIFIED;
        } else {
            epdVar = (epd) nwdVar.get(valueOf);
        }
        return bh4.q("Response Code: ", epdVar.toString(), ", Debug Message: ", this.c);
    }
}
