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
        qmd qmdVar;
        int i = this.a;
        int i2 = gsd.a;
        ztd ztdVar = qmd.c;
        Integer valueOf = Integer.valueOf(i);
        if (!ztdVar.containsKey(valueOf)) {
            qmdVar = qmd.RESPONSE_CODE_UNSPECIFIED;
        } else {
            qmdVar = (qmd) ztdVar.get(valueOf);
        }
        return en4.q("Response Code: ", qmdVar.toString(), ", Debug Message: ", this.c);
    }
}
