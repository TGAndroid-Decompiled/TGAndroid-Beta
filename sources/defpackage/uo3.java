package defpackage;
public final class uo3 implements Runnable {
    public final byte a = 1;
    public final String b;
    public final yjf c;

    public uo3(yjf yjfVar, String str) {
        this.c = yjfVar;
        this.b = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yjf yjfVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                yjfVar.a(str);
                return;
            default:
                pm.h3(new e49(yjfVar, r39.c(str, pm.M(240.0f), x54.M, 0.75f, null), (byte) 9));
                return;
        }
    }

    public uo3(String str, yjf yjfVar) {
        this.b = str;
        this.c = yjfVar;
    }
}
