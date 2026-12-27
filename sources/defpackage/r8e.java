package defpackage;
public final class r8e implements Runnable {
    public final byte a;
    public final l9e b;
    public final String c;
    public final vh7 d;
    public final long e;
    public final int f;

    public r8e(l9e l9eVar, String str, vh7 vh7Var, long j, int i, byte b) {
        this.a = b;
        this.b = l9eVar;
        this.c = str;
        this.d = vh7Var;
        this.e = j;
        this.f = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                l9e l9eVar = this.b;
                vh7 vh7Var = this.d;
                long j = this.e;
                int i = this.f;
                nzg.b(str, new v8e(l9eVar, vh7Var, j, i), new v8e(l9eVar, vh7Var, j, i), false);
                return;
            default:
                if (str == null) {
                    str = "und";
                }
                vh7 vh7Var2 = this.d;
                vh7Var2.k.originalLanguage = str;
                l9e l9eVar2 = this.b;
                l9eVar2.getMessagesStorage().d2(this.e, vh7Var2.k);
                l9eVar2.y.remove(Integer.valueOf(this.f));
                l9eVar2.f(vh7Var2);
                return;
        }
    }
}
