package defpackage;
public final class bma implements Runnable {
    public final byte a;
    public final cma b;

    public bma(cma cmaVar, byte b) {
        this.a = b;
        this.b = cmaVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        cma cmaVar = this.b;
        switch (b) {
            case 0:
                String str2 = cmaVar.b.text;
                if (str2 != null && str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = wi6.M0(2131754704, null);
                } else {
                    str = wi6.M0(2131751061, null) + "\n" + cmaVar.b.text;
                }
                dk.r0(cmaVar.c, wi6.M0(2131753880, null), str, null);
                return;
            default:
                dk.r0(cmaVar.c, wi6.M0(2131753880, null), wi6.M0(2131751061, null), null);
                return;
        }
    }
}
