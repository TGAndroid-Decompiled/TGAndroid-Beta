package defpackage;
public final class k9c implements Runnable {
    public final byte a;
    public final dac b;
    public final String c;
    public final a87 d;
    public final long e;
    public final int f;

    public k9c(dac dacVar, String str, a87 a87Var, long j, int i, byte b) {
        this.a = b;
        this.b = dacVar;
        this.c = str;
        this.d = a87Var;
        this.e = j;
        this.f = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                dac dacVar = this.b;
                a87 a87Var = this.d;
                long j = this.e;
                int i = this.f;
                lxe.b(str, new o9c(dacVar, a87Var, j, i), new o9c(dacVar, a87Var, j, i), false);
                return;
            default:
                if (str == null) {
                    str = "und";
                }
                a87 a87Var2 = this.d;
                a87Var2.k.originalLanguage = str;
                dac dacVar2 = this.b;
                dacVar2.getMessagesStorage().Z1(this.e, a87Var2.k);
                dacVar2.w.remove(Integer.valueOf(this.f));
                dacVar2.e(a87Var2);
                return;
        }
    }
}
