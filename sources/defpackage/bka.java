package defpackage;
public final class bka implements Runnable {
    public final byte a;
    public final cka b;

    public bka(cka ckaVar, byte b) {
        this.a = b;
        this.b = ckaVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        cka ckaVar = this.b;
        switch (b) {
            case 0:
                String str2 = ckaVar.b.text;
                if (str2 != null && str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = hi6.M0(2131754704, null);
                } else {
                    str = hi6.M0(2131751064, null) + "\n" + ckaVar.b.text;
                }
                dk.r0(ckaVar.c, hi6.M0(2131753880, null), str, null);
                return;
            default:
                dk.r0(ckaVar.c, hi6.M0(2131753880, null), hi6.M0(2131751064, null), null);
                return;
        }
    }
}
