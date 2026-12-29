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
        ihg ihgVar;
        int i = this.a;
        int i2 = xmg.a;
        qog qogVar = ihg.c;
        Integer valueOf = Integer.valueOf(i);
        if (!qogVar.containsKey(valueOf)) {
            ihgVar = ihg.RESPONSE_CODE_UNSPECIFIED;
        } else {
            ihgVar = (ihg) qogVar.get(valueOf);
        }
        return zt6.p("Response Code: ", ihgVar.toString(), ", Debug Message: ", this.c);
    }
}
