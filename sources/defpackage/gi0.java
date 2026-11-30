package defpackage;
public final class gi0 {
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
        vid vidVar;
        int i = this.a;
        int i2 = lod.a;
        eqd eqdVar = vid.c;
        Integer valueOf = Integer.valueOf(i);
        if (!eqdVar.containsKey(valueOf)) {
            vidVar = vid.RESPONSE_CODE_UNSPECIFIED;
        } else {
            vidVar = (vid) eqdVar.get(valueOf);
        }
        return me4.q("Response Code: ", vidVar.toString(), ", Debug Message: ", this.c);
    }
}
