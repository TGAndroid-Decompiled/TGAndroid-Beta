package defpackage;
public final class fac implements Runnable {
    public final byte a;
    public final yac b;
    public final String c;
    public final s87 d;
    public final long e;
    public final int f;

    public fac(yac yacVar, String str, s87 s87Var, long j, int i, byte b) {
        this.a = b;
        this.b = yacVar;
        this.c = str;
        this.d = s87Var;
        this.e = j;
        this.f = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                yac yacVar = this.b;
                s87 s87Var = this.d;
                long j = this.e;
                int i = this.f;
                jye.b(str, new jac(yacVar, s87Var, j, i), new jac(yacVar, s87Var, j, i), false);
                return;
            default:
                if (str == null) {
                    str = "und";
                }
                s87 s87Var2 = this.d;
                s87Var2.k.originalLanguage = str;
                yac yacVar2 = this.b;
                yacVar2.getMessagesStorage().Z1(this.e, s87Var2.k);
                yacVar2.w.remove(Integer.valueOf(this.f));
                yacVar2.e(s87Var2);
                return;
        }
    }
}
