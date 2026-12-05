package defpackage;
public final class fj0 {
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
        god godVar;
        int i = this.a;
        int i2 = wtd.a;
        pvd pvdVar = god.c;
        Integer valueOf = Integer.valueOf(i);
        if (!pvdVar.containsKey(valueOf)) {
            godVar = god.RESPONSE_CODE_UNSPECIFIED;
        } else {
            godVar = (god) pvdVar.get(valueOf);
        }
        return tg4.r("Response Code: ", godVar.toString(), ", Debug Message: ", this.c);
    }
}
