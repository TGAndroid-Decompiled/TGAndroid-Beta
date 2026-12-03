package defpackage;
public final class gac implements Runnable {
    public final byte a;
    public final zac b;
    public final String c;
    public final u87 d;
    public final long e;
    public final int f;

    public gac(zac zacVar, String str, u87 u87Var, long j, int i, byte b) {
        this.a = b;
        this.b = zacVar;
        this.c = str;
        this.d = u87Var;
        this.e = j;
        this.f = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                zac zacVar = this.b;
                u87 u87Var = this.d;
                long j = this.e;
                int i = this.f;
                jye.b(str, new kac(zacVar, u87Var, j, i), new kac(zacVar, u87Var, j, i), false);
                return;
            default:
                if (str == null) {
                    str = "und";
                }
                u87 u87Var2 = this.d;
                u87Var2.k.originalLanguage = str;
                zac zacVar2 = this.b;
                zacVar2.getMessagesStorage().a2(this.e, u87Var2.k);
                zacVar2.w.remove(Integer.valueOf(this.f));
                zacVar2.e(u87Var2);
                return;
        }
    }
}
