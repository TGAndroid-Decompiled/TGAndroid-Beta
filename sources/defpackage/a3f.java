package defpackage;
public final class a3f implements Runnable {
    public final byte a;
    public final x3f b;
    public final String c;
    public final dc7 d;
    public final long e;
    public final int f;

    public a3f(x3f x3fVar, String str, dc7 dc7Var, long j, int i, byte b) {
        this.a = b;
        this.b = x3fVar;
        this.c = str;
        this.d = dc7Var;
        this.e = j;
        this.f = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                x3f x3fVar = this.b;
                dc7 dc7Var = this.d;
                long j = this.e;
                int i = this.f;
                e66.b(str, new g3f(x3fVar, dc7Var, j, i), new g3f(x3fVar, dc7Var, j, i), false);
                return;
            default:
                if (str == null) {
                    str = "und";
                }
                dc7 dc7Var2 = this.d;
                dc7Var2.k.originalLanguage = str;
                x3f x3fVar2 = this.b;
                x3fVar2.getMessagesStorage().e2(this.e, dc7Var2.k);
                x3fVar2.y.remove(Integer.valueOf(this.f));
                x3fVar2.h(dc7Var2);
                return;
        }
    }
}
