package defpackage;
public final class i7c implements Runnable {
    public final byte a;
    public final b8c b;
    public final String c;
    public final s67 d;
    public final long e;
    public final int f;

    public i7c(b8c b8cVar, String str, s67 s67Var, long j, int i, byte b) {
        this.a = b;
        this.b = b8cVar;
        this.c = str;
        this.d = s67Var;
        this.e = j;
        this.f = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                b8c b8cVar = this.b;
                s67 s67Var = this.d;
                long j = this.e;
                int i = this.f;
                jue.b(str, new m7c(b8cVar, s67Var, j, i), new m7c(b8cVar, s67Var, j, i), false);
                return;
            default:
                if (str == null) {
                    str = "und";
                }
                s67 s67Var2 = this.d;
                s67Var2.k.originalLanguage = str;
                b8c b8cVar2 = this.b;
                b8cVar2.getMessagesStorage().Z1(this.e, s67Var2.k);
                b8cVar2.w.remove(Integer.valueOf(this.f));
                b8cVar2.e(s67Var2);
                return;
        }
    }
}
