package defpackage;
public final class eoc implements Runnable {
    public final byte a;
    public final yoc b;
    public final String c;
    public final qh7 d;
    public final long e;
    public final int f;

    public eoc(yoc yocVar, String str, qh7 qh7Var, long j, int i, byte b) {
        this.a = b;
        this.b = yocVar;
        this.c = str;
        this.d = qh7Var;
        this.e = j;
        this.f = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                yoc yocVar = this.b;
                qh7 qh7Var = this.d;
                long j = this.e;
                int i = this.f;
                yef.b(str, new ioc(yocVar, qh7Var, j, i), new ioc(yocVar, qh7Var, j, i), false);
                return;
            default:
                if (str == null) {
                    str = "und";
                }
                qh7 qh7Var2 = this.d;
                qh7Var2.k.originalLanguage = str;
                yoc yocVar2 = this.b;
                yocVar2.getMessagesStorage().c2(this.e, qh7Var2.k);
                yocVar2.x.remove(Integer.valueOf(this.f));
                yocVar2.f(qh7Var2);
                return;
        }
    }
}
