package defpackage;
public final class hp3 implements Runnable {
    public final byte a = 1;
    public final String b;
    public final xkc c;

    public hp3(xkc xkcVar, String str) {
        this.c = xkcVar;
        this.b = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xkc xkcVar = this.c;
        String str = this.b;
        switch (b) {
            case 0:
                xkcVar.a(str);
                return;
            default:
                am.f3(new iz8(xkcVar, r69.c(str, am.M(240.0f), a74.M, 0.75f, null), (byte) 19));
                return;
        }
    }

    public hp3(String str, xkc xkcVar) {
        this.b = str;
        this.c = xkcVar;
    }
}
