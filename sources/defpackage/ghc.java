package defpackage;
public final class ghc implements Runnable {
    public final byte a;
    public final bic b;
    public final String c;
    public final fc7 d;
    public final long e;
    public final int f;

    public ghc(bic bicVar, String str, fc7 fc7Var, long j, int i, byte b) {
        this.a = b;
        this.b = bicVar;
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
                bic bicVar = this.b;
                fc7 fc7Var = this.d;
                long j = this.e;
                int i = this.f;
                f6f.b(str, new khc(bicVar, fc7Var, j, i), new khc(bicVar, fc7Var, j, i), false);
                return;
            default:
                if (str == null) {
                    str = "und";
                }
                fc7 fc7Var2 = this.d;
                fc7Var2.k.originalLanguage = str;
                bic bicVar2 = this.b;
                bicVar2.getMessagesStorage().c2(this.e, fc7Var2.k);
                bicVar2.x.remove(Integer.valueOf(this.f));
                bicVar2.f(fc7Var2);
                return;
        }
    }
}
