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
        zqd zqdVar;
        int i = this.a;
        int i2 = owd.a;
        iyd iydVar = zqd.c;
        Integer valueOf = Integer.valueOf(i);
        if (!iydVar.containsKey(valueOf)) {
            zqdVar = zqd.RESPONSE_CODE_UNSPECIFIED;
        } else {
            zqdVar = (zqd) iydVar.get(valueOf);
        }
        return io4.q("Response Code: ", zqdVar.toString(), ", Debug Message: ", this.c);
    }
}
