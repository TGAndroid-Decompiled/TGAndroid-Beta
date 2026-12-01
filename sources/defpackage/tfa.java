package defpackage;
public final class tfa implements Runnable {
    public final byte a;
    public final ufa b;

    public tfa(ufa ufaVar, byte b) {
        this.a = b;
        this.b = ufaVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        ufa ufaVar = this.b;
        switch (b) {
            case 0:
                String str2 = ufaVar.b.text;
                if (str2 != null && str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = ue6.M0(2131754704, null);
                } else {
                    str = ue6.M0(2131751062, null) + "\n" + ufaVar.b.text;
                }
                ij.r0(ufaVar.c, ue6.M0(2131753879, null), str, null);
                return;
            default:
                ij.r0(ufaVar.c, ue6.M0(2131753879, null), ue6.M0(2131751062, null), null);
                return;
        }
    }
}
