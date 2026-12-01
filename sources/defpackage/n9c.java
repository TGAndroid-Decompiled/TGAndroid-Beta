package defpackage;
public final class n9c implements Runnable {
    public final byte a;
    public final gac b;
    public final String c;
    public final z77 d;
    public final long e;
    public final int f;

    public n9c(gac gacVar, String str, z77 z77Var, long j, int i, byte b) {
        this.a = b;
        this.b = gacVar;
        this.c = str;
        this.d = z77Var;
        this.e = j;
        this.f = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                gac gacVar = this.b;
                z77 z77Var = this.d;
                long j = this.e;
                int i = this.f;
                mxe.b(str, new r9c(gacVar, z77Var, j, i), new r9c(gacVar, z77Var, j, i), false);
                return;
            default:
                if (str == null) {
                    str = "und";
                }
                z77 z77Var2 = this.d;
                z77Var2.k.originalLanguage = str;
                gac gacVar2 = this.b;
                gacVar2.getMessagesStorage().Z1(this.e, z77Var2.k);
                gacVar2.w.remove(Integer.valueOf(this.f));
                gacVar2.e(z77Var2);
                return;
        }
    }
}
