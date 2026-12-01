package defpackage;
public final class sfa implements Runnable {
    public final byte a;
    public final tfa b;

    public sfa(tfa tfaVar, byte b) {
        this.a = b;
        this.b = tfaVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        tfa tfaVar = this.b;
        switch (b) {
            case 0:
                String str2 = tfaVar.b.text;
                if (str2 != null && str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = ve6.M0(2131754704, null);
                } else {
                    str = ve6.M0(2131751062, null) + "\n" + tfaVar.b.text;
                }
                ij.r0(tfaVar.c, ve6.M0(2131753879, null), str, null);
                return;
            default:
                ij.r0(tfaVar.c, ve6.M0(2131753879, null), ve6.M0(2131751062, null), null);
                return;
        }
    }
}
