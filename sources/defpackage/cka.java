package defpackage;
public final class cka implements Runnable {
    public final byte a;
    public final dka b;

    public cka(dka dkaVar, byte b) {
        this.a = b;
        this.b = dkaVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        dka dkaVar = this.b;
        switch (b) {
            case 0:
                String str2 = dkaVar.b.text;
                if (str2 != null && str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = ii6.M0(2131754704, null);
                } else {
                    str = ii6.M0(2131751064, null) + "\n" + dkaVar.b.text;
                }
                dk.r0(dkaVar.c, ii6.M0(2131753880, null), str, null);
                return;
            default:
                dk.r0(dkaVar.c, ii6.M0(2131753880, null), ii6.M0(2131751064, null), null);
                return;
        }
    }
}
