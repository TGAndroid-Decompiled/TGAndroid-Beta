package defpackage;
public final class tcc implements Runnable {
    public final byte a;
    public final ndc b;
    public final String c;
    public final pa7 d;
    public final long e;
    public final int f;

    public tcc(ndc ndcVar, String str, pa7 pa7Var, long j, int i, byte b) {
        this.a = b;
        this.b = ndcVar;
        this.c = str;
        this.d = pa7Var;
        this.e = j;
        this.f = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                ndc ndcVar = this.b;
                pa7 pa7Var = this.d;
                long j = this.e;
                int i = this.f;
                z0f.b(str, new xcc(ndcVar, pa7Var, j, i), new xcc(ndcVar, pa7Var, j, i), false);
                return;
            default:
                if (str == null) {
                    str = "und";
                }
                pa7 pa7Var2 = this.d;
                pa7Var2.k.originalLanguage = str;
                ndc ndcVar2 = this.b;
                ndcVar2.getMessagesStorage().a2(this.e, pa7Var2.k);
                ndcVar2.x.remove(Integer.valueOf(this.f));
                ndcVar2.f(pa7Var2);
                return;
        }
    }
}
