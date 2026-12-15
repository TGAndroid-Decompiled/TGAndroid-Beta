package defpackage;
public final class qj0 {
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
        pqd pqdVar;
        int i = this.a;
        int i2 = ewd.a;
        yxd yxdVar = pqd.c;
        Integer valueOf = Integer.valueOf(i);
        if (!yxdVar.containsKey(valueOf)) {
            pqdVar = pqd.RESPONSE_CODE_UNSPECIFIED;
        } else {
            pqdVar = (pqd) yxdVar.get(valueOf);
        }
        return go4.q("Response Code: ", pqdVar.toString(), ", Debug Message: ", this.c);
    }
}
