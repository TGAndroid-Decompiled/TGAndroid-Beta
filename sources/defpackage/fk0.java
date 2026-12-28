package defpackage;
public final class fk0 {
    public int a;
    public int b;
    public String c;

    public static g1 a() {
        ?? obj = new Object();
        obj.b = 0;
        obj.c = "";
        return obj;
    }

    public final String toString() {
        odg odgVar;
        int i = this.a;
        int i2 = djg.a;
        wkg wkgVar = odg.c;
        Integer valueOf = Integer.valueOf(i);
        if (!wkgVar.containsKey(valueOf)) {
            odgVar = odg.RESPONSE_CODE_UNSPECIFIED;
        } else {
            odgVar = (odg) wkgVar.get(valueOf);
        }
        return ss6.p("Response Code: ", odgVar.toString(), ", Debug Message: ", this.c);
    }
}
