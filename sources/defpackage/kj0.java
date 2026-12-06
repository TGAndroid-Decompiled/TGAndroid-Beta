package defpackage;
public final class kj0 {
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
        lod lodVar;
        int i = this.a;
        int i2 = bud.a;
        uvd uvdVar = lod.c;
        Integer valueOf = Integer.valueOf(i);
        if (!uvdVar.containsKey(valueOf)) {
            lodVar = lod.RESPONSE_CODE_UNSPECIFIED;
        } else {
            lodVar = (lod) uvdVar.get(valueOf);
        }
        return xg4.q("Response Code: ", lodVar.toString(), ", Debug Message: ", this.c);
    }
}
