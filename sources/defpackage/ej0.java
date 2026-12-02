package defpackage;
public final class ej0 {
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
        rmd rmdVar;
        int i = this.a;
        int i2 = hsd.a;
        aud audVar = rmd.c;
        Integer valueOf = Integer.valueOf(i);
        if (!audVar.containsKey(valueOf)) {
            rmdVar = rmd.RESPONSE_CODE_UNSPECIFIED;
        } else {
            rmdVar = (rmd) audVar.get(valueOf);
        }
        return jg4.q("Response Code: ", rmdVar.toString(), ", Debug Message: ", this.c);
    }
}
