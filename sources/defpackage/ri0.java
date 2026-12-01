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
        nld nldVar;
        int i = this.a;
        int i2 = drd.a;
        xsd xsdVar = nld.c;
        Integer valueOf = Integer.valueOf(i);
        if (!xsdVar.containsKey(valueOf)) {
            nldVar = nld.RESPONSE_CODE_UNSPECIFIED;
        } else {
            nldVar = (nld) xsdVar.get(valueOf);
        }
        return nf4.r("Response Code: ", nldVar.toString(), ", Debug Message: ", this.c);
    }
}
