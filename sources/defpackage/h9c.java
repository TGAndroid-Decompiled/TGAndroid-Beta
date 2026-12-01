package defpackage;
public final class h9c implements Runnable {
    public final byte a;
    public final aac b;
    public final String c;
    public final z77 d;
    public final long e;
    public final int f;

    public h9c(aac aacVar, String str, z77 z77Var, long j, int i, byte b) {
        this.a = b;
        this.b = aacVar;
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
                aac aacVar = this.b;
                z77 z77Var = this.d;
                long j = this.e;
                int i = this.f;
                ixe.b(str, new l9c(aacVar, z77Var, j, i), new l9c(aacVar, z77Var, j, i), false);
                return;
            default:
                if (str == null) {
                    str = "und";
                }
                z77 z77Var2 = this.d;
                z77Var2.k.originalLanguage = str;
                aac aacVar2 = this.b;
                aacVar2.getMessagesStorage().Z1(this.e, z77Var2.k);
                aacVar2.w.remove(Integer.valueOf(this.f));
                aacVar2.e(z77Var2);
                return;
        }
    }
}
