package defpackage;
public final class tbc implements Runnable {
    public final byte a;
    public final ncc b;
    public final String c;
    public final e97 d;
    public final long e;
    public final int f;

    public tbc(ncc nccVar, String str, e97 e97Var, long j, int i, byte b) {
        this.a = b;
        this.b = nccVar;
        this.c = str;
        this.d = e97Var;
        this.e = j;
        this.f = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                ncc nccVar = this.b;
                e97 e97Var = this.d;
                long j = this.e;
                int i = this.f;
                a0f.b(str, new xbc(nccVar, e97Var, j, i), new xbc(nccVar, e97Var, j, i), false);
                return;
            default:
                if (str == null) {
                    str = "und";
                }
                e97 e97Var2 = this.d;
                e97Var2.k.originalLanguage = str;
                ncc nccVar2 = this.b;
                nccVar2.getMessagesStorage().a2(this.e, e97Var2.k);
                nccVar2.x.remove(Integer.valueOf(this.f));
                nccVar2.f(e97Var2);
                return;
        }
    }
}
