package defpackage;
public final class gi0 {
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
        nkd nkdVar;
        int i = this.a;
        int i2 = dqd.a;
        wrd wrdVar = nkd.c;
        Integer valueOf = Integer.valueOf(i);
        if (!wrdVar.containsKey(valueOf)) {
            nkdVar = nkd.RESPONSE_CODE_UNSPECIFIED;
        } else {
            nkdVar = (nkd) wrdVar.get(valueOf);
        }
        return se4.r("Response Code: ", nkdVar.toString(), ", Debug Message: ", this.c);
    }
}
