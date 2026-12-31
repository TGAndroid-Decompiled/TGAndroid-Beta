package defpackage;
public final class ibf implements Runnable {
    public final byte a;
    public final ecf b;
    public final String c;
    public final z77 d;
    public final long e;
    public final int f;

    public ibf(ecf ecfVar, String str, z77 z77Var, long j, int i, byte b) {
        this.a = b;
        this.b = ecfVar;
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
                ecf ecfVar = this.b;
                z77 z77Var = this.d;
                long j = this.e;
                int i = this.f;
                t26.b(str, new obf(ecfVar, z77Var, j, i), new obf(ecfVar, z77Var, j, i), false);
                return;
            default:
                if (str == null) {
                    str = "und";
                }
                z77 z77Var2 = this.d;
                z77Var2.k.originalLanguage = str;
                ecf ecfVar2 = this.b;
                ecfVar2.getMessagesStorage().e2(this.e, z77Var2.k);
                ecfVar2.y.remove(Integer.valueOf(this.f));
                ecfVar2.h(z77Var2);
                return;
        }
    }
}
