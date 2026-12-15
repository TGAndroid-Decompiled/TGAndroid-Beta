package defpackage;
public final class pec implements Runnable {
    public final byte a;
    public final jfc b;
    public final String c;
    public final bb7 d;
    public final long e;
    public final int f;

    public pec(jfc jfcVar, String str, bb7 bb7Var, long j, int i, byte b) {
        this.a = b;
        this.b = jfcVar;
        this.c = str;
        this.d = bb7Var;
        this.e = j;
        this.f = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                jfc jfcVar = this.b;
                bb7 bb7Var = this.d;
                long j = this.e;
                int i = this.f;
                c3f.b(str, new tec(jfcVar, bb7Var, j, i), new tec(jfcVar, bb7Var, j, i), false);
                return;
            default:
                if (str == null) {
                    str = "und";
                }
                bb7 bb7Var2 = this.d;
                bb7Var2.k.originalLanguage = str;
                jfc jfcVar2 = this.b;
                jfcVar2.getMessagesStorage().c2(this.e, bb7Var2.k);
                jfcVar2.x.remove(Integer.valueOf(this.f));
                jfcVar2.f(bb7Var2);
                return;
        }
    }
}
