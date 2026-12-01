package defpackage;
public final class pfa implements Runnable {
    public final byte a;
    public final qfa b;

    public pfa(qfa qfaVar, byte b) {
        this.a = b;
        this.b = qfaVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        qfa qfaVar = this.b;
        switch (b) {
            case 0:
                String str2 = qfaVar.b.text;
                if (str2 != null && str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = ue6.M0(2131754704, null);
                } else {
                    str = ue6.M0(2131751062, null) + "\n" + qfaVar.b.text;
                }
                ij.r0(qfaVar.c, ue6.M0(2131753879, null), str, null);
                return;
            default:
                ij.r0(qfaVar.c, ue6.M0(2131753879, null), ue6.M0(2131751062, null), null);
                return;
        }
    }
}
