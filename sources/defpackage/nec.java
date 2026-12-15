package defpackage;
public final class nec implements Runnable {
    public final byte a;
    public final hfc b;
    public final String c;
    public final ab7 d;
    public final long e;
    public final int f;

    public nec(hfc hfcVar, String str, ab7 ab7Var, long j, int i, byte b) {
        this.a = b;
        this.b = hfcVar;
        this.c = str;
        this.d = ab7Var;
        this.e = j;
        this.f = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                hfc hfcVar = this.b;
                ab7 ab7Var = this.d;
                long j = this.e;
                int i = this.f;
                a3f.b(str, new rec(hfcVar, ab7Var, j, i), new rec(hfcVar, ab7Var, j, i), false);
                return;
            default:
                if (str == null) {
                    str = "und";
                }
                ab7 ab7Var2 = this.d;
                ab7Var2.k.originalLanguage = str;
                hfc hfcVar2 = this.b;
                hfcVar2.getMessagesStorage().c2(this.e, ab7Var2.k);
                hfcVar2.x.remove(Integer.valueOf(this.f));
                hfcVar2.f(ab7Var2);
                return;
        }
    }
}
