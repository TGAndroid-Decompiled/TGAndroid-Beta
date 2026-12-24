package defpackage;
public final class ghc implements Runnable {
    public final byte a;
    public final aic b;
    public final String c;
    public final fc7 d;
    public final long e;
    public final int f;

    public ghc(aic aicVar, String str, fc7 fc7Var, long j, int i, byte b) {
        this.a = b;
        this.b = aicVar;
        this.c = str;
        this.d = fc7Var;
        this.e = j;
        this.f = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                aic aicVar = this.b;
                fc7 fc7Var = this.d;
                long j = this.e;
                int i = this.f;
                e6f.b(str, new khc(aicVar, fc7Var, j, i), new khc(aicVar, fc7Var, j, i), false);
                return;
            default:
                if (str == null) {
                    str = "und";
                }
                fc7 fc7Var2 = this.d;
                fc7Var2.k.originalLanguage = str;
                aic aicVar2 = this.b;
                aicVar2.getMessagesStorage().c2(this.e, fc7Var2.k);
                aicVar2.x.remove(Integer.valueOf(this.f));
                aicVar2.f(fc7Var2);
                return;
        }
    }
}
