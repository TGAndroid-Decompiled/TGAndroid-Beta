package defpackage;
public final class oia implements Runnable {
    public final byte a;
    public final pia b;

    public oia(pia piaVar, byte b) {
        this.a = b;
        this.b = piaVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        pia piaVar = this.b;
        switch (b) {
            case 0:
                String str2 = piaVar.b.text;
                if (str2 != null && str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = jh6.M0(2131754704, null);
                } else {
                    str = jh6.M0(2131751064, null) + "\n" + piaVar.b.text;
                }
                ck.r0(piaVar.c, jh6.M0(2131753880, null), str, null);
                return;
            default:
                ck.r0(piaVar.c, jh6.M0(2131753880, null), jh6.M0(2131751064, null), null);
                return;
        }
    }
}
