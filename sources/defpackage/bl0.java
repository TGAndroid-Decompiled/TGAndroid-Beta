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
        q2e q2eVar;
        int i = this.a;
        int i2 = f8e.a;
        z9e z9eVar = q2e.c;
        Integer valueOf = Integer.valueOf(i);
        if (!z9eVar.containsKey(valueOf)) {
            q2eVar = q2e.RESPONSE_CODE_UNSPECIFIED;
        } else {
            q2eVar = (q2e) z9eVar.get(valueOf);
        }
        return jz6.o("Response Code: ", q2eVar.toString(), ", Debug Message: ", this.c);
    }
}
