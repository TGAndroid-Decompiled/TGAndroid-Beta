package defpackage;
public final class ri0 {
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
        qld qldVar;
        int i = this.a;
        int i2 = grd.a;
        atd atdVar = qld.c;
        Integer valueOf = Integer.valueOf(i);
        if (!atdVar.containsKey(valueOf)) {
            qldVar = qld.RESPONSE_CODE_UNSPECIFIED;
        } else {
            qldVar = (qld) atdVar.get(valueOf);
        }
        return of4.r("Response Code: ", qldVar.toString(), ", Debug Message: ", this.c);
    }
}
