package defpackage;
public final class bl0 {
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
        z3e z3eVar;
        int i = this.a;
        int i2 = o9e.a;
        hbe hbeVar = z3e.c;
        Integer valueOf = Integer.valueOf(i);
        if (!hbeVar.containsKey(valueOf)) {
            z3eVar = z3e.RESPONSE_CODE_UNSPECIFIED;
        } else {
            z3eVar = (z3e) hbeVar.get(valueOf);
        }
        return yz6.n("Response Code: ", z3eVar.toString(), ", Debug Message: ", this.c);
    }
}
