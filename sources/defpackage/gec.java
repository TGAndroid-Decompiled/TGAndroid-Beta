package defpackage;
public final class gec implements Runnable {
    public final byte a;
    public final afc b;
    public final String c;
    public final xa7 d;
    public final long e;
    public final int f;

    public gec(afc afcVar, String str, xa7 xa7Var, long j, int i, byte b) {
        this.a = b;
        this.b = afcVar;
        this.c = str;
        this.d = xa7Var;
        this.e = j;
        this.f = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                afc afcVar = this.b;
                xa7 xa7Var = this.d;
                long j = this.e;
                int i = this.f;
                q2f.b(str, new kec(afcVar, xa7Var, j, i), new kec(afcVar, xa7Var, j, i), false);
                return;
            default:
                if (str == null) {
                    str = "und";
                }
                xa7 xa7Var2 = this.d;
                xa7Var2.k.originalLanguage = str;
                afc afcVar2 = this.b;
                afcVar2.getMessagesStorage().b2(this.e, xa7Var2.k);
                afcVar2.x.remove(Integer.valueOf(this.f));
                afcVar2.f(xa7Var2);
                return;
        }
    }
}
