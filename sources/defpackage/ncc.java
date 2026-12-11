package defpackage;
public final class ncc implements Runnable {
    public final byte a;
    public final hdc b;
    public final String c;
    public final ca7 d;
    public final long e;
    public final int f;

    public ncc(hdc hdcVar, String str, ca7 ca7Var, long j, int i, byte b) {
        this.a = b;
        this.b = hdcVar;
        this.c = str;
        this.d = ca7Var;
        this.e = j;
        this.f = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                hdc hdcVar = this.b;
                ca7 ca7Var = this.d;
                long j = this.e;
                int i = this.f;
                q0f.b(str, new rcc(hdcVar, ca7Var, j, i), new rcc(hdcVar, ca7Var, j, i), false);
                return;
            default:
                if (str == null) {
                    str = "und";
                }
                ca7 ca7Var2 = this.d;
                ca7Var2.k.originalLanguage = str;
                hdc hdcVar2 = this.b;
                hdcVar2.getMessagesStorage().a2(this.e, ca7Var2.k);
                hdcVar2.x.remove(Integer.valueOf(this.f));
                hdcVar2.f(ca7Var2);
                return;
        }
    }
}
