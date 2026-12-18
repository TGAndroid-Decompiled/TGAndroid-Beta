package defpackage;
public final class bk0 {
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
        l1e l1eVar;
        int i = this.a;
        int i2 = z6e.a;
        s8e s8eVar = l1e.c;
        Integer valueOf = Integer.valueOf(i);
        if (!s8eVar.containsKey(valueOf)) {
            l1eVar = l1e.RESPONSE_CODE_UNSPECIFIED;
        } else {
            l1eVar = (l1e) s8eVar.get(valueOf);
        }
        return ny6.n("Response Code: ", l1eVar.toString(), ", Debug Message: ", this.c);
    }
}
