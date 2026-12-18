package defpackage;
public final class asa implements Runnable {
    public final byte a;
    public final bsa b;

    public asa(bsa bsaVar, byte b) {
        this.a = b;
        this.b = bsaVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        bsa bsaVar = this.b;
        switch (b) {
            case 0:
                String str2 = bsaVar.b.text;
                if (str2 != null && str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = on6.M0(2131754704, null);
                } else {
                    str = on6.M0(2131751064, null) + "\n" + bsaVar.b.text;
                }
                ek.r0(bsaVar.c, on6.M0(2131753880, null), str, null);
                return;
            default:
                ek.r0(bsaVar.c, on6.M0(2131753880, null), on6.M0(2131751064, null), null);
                return;
        }
    }
}
