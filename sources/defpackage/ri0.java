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
        rld rldVar;
        int i = this.a;
        int i2 = hrd.a;
        btd btdVar = rld.c;
        Integer valueOf = Integer.valueOf(i);
        if (!btdVar.containsKey(valueOf)) {
            rldVar = rld.RESPONSE_CODE_UNSPECIFIED;
        } else {
            rldVar = (rld) btdVar.get(valueOf);
        }
        return nf4.r("Response Code: ", rldVar.toString(), ", Debug Message: ", this.c);
    }
}
