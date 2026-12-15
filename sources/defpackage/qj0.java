package defpackage;
public final class qj0 {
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
        brd brdVar;
        int i = this.a;
        int i2 = qwd.a;
        kyd kydVar = brd.c;
        Integer valueOf = Integer.valueOf(i);
        if (!kydVar.containsKey(valueOf)) {
            brdVar = brd.RESPONSE_CODE_UNSPECIFIED;
        } else {
            brdVar = (brd) kydVar.get(valueOf);
        }
        return jo4.q("Response Code: ", brdVar.toString(), ", Debug Message: ", this.c);
    }
}
