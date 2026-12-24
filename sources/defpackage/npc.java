package defpackage;
public final class npc implements Runnable {
    public final byte a;
    public final hqc b;
    public final String c;
    public final fi7 d;
    public final long e;
    public final int f;

    public npc(hqc hqcVar, String str, fi7 fi7Var, long j, int i, byte b) {
        this.a = b;
        this.b = hqcVar;
        this.c = str;
        this.d = fi7Var;
        this.e = j;
        this.f = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                hqc hqcVar = this.b;
                fi7 fi7Var = this.d;
                long j = this.e;
                int i = this.f;
                ggf.b(str, new rpc(hqcVar, fi7Var, j, i), new rpc(hqcVar, fi7Var, j, i), false);
                return;
            default:
                if (str == null) {
                    str = "und";
                }
                fi7 fi7Var2 = this.d;
                fi7Var2.k.originalLanguage = str;
                hqc hqcVar2 = this.b;
                hqcVar2.getMessagesStorage().c2(this.e, fi7Var2.k);
                hqcVar2.x.remove(Integer.valueOf(this.f));
                hqcVar2.f(fi7Var2);
                return;
        }
    }
}
