package defpackage;
public final class gac implements Runnable {
    public final byte a;
    public final zac b;
    public final String c;
    public final t87 d;
    public final long e;
    public final int f;

    public gac(zac zacVar, String str, t87 t87Var, long j, int i, byte b) {
        this.a = b;
        this.b = zacVar;
        this.c = str;
        this.d = t87Var;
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
                t87 t87Var = this.d;
                long j = this.e;
                int i = this.f;
                kye.b(str, new kac(zacVar, t87Var, j, i), new kac(zacVar, t87Var, j, i), false);
                return;
            default:
                if (str == null) {
                    str = "und";
                }
                t87 t87Var2 = this.d;
                t87Var2.k.originalLanguage = str;
                zac zacVar2 = this.b;
                zacVar2.getMessagesStorage().Z1(this.e, t87Var2.k);
                zacVar2.w.remove(Integer.valueOf(this.f));
                zacVar2.e(t87Var2);
                return;
        }
    }
}
