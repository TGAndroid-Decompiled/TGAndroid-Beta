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
        xod xodVar;
        int i = this.a;
        int i2 = nud.a;
        gwd gwdVar = xod.c;
        Integer valueOf = Integer.valueOf(i);
        if (!gwdVar.containsKey(valueOf)) {
            xodVar = xod.RESPONSE_CODE_UNSPECIFIED;
        } else {
            xodVar = (xod) gwdVar.get(valueOf);
        }
        return ah4.q("Response Code: ", xodVar.toString(), ", Debug Message: ", this.c);
    }
}
