package defpackage;
public final class hnc implements Runnable {
    public final byte a;
    public final boc b;
    public final String c;
    public final ug7 d;
    public final long e;
    public final int f;

    public hnc(boc bocVar, String str, ug7 ug7Var, long j, int i, byte b) {
        this.a = b;
        this.b = bocVar;
        this.c = str;
        this.d = ug7Var;
        this.e = j;
        this.f = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        switch (b) {
            case 0:
                boc bocVar = this.b;
                ug7 ug7Var = this.d;
                long j = this.e;
                int i = this.f;
                tdf.b(str, new lnc(bocVar, ug7Var, j, i), new lnc(bocVar, ug7Var, j, i), false);
                return;
            default:
                if (str == null) {
                    str = "und";
                }
                ug7 ug7Var2 = this.d;
                ug7Var2.k.originalLanguage = str;
                boc bocVar2 = this.b;
                bocVar2.getMessagesStorage().c2(this.e, ug7Var2.k);
                bocVar2.x.remove(Integer.valueOf(this.f));
                bocVar2.f(ug7Var2);
                return;
        }
    }
}
