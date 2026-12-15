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
        drd drdVar;
        int i = this.a;
        int i2 = swd.a;
        myd mydVar = drd.c;
        Integer valueOf = Integer.valueOf(i);
        if (!mydVar.containsKey(valueOf)) {
            drdVar = drd.RESPONSE_CODE_UNSPECIFIED;
        } else {
            drdVar = (drd) mydVar.get(valueOf);
        }
        return jo4.q("Response Code: ", drdVar.toString(), ", Debug Message: ", this.c);
    }
}
