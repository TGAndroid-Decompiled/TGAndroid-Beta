package defpackage;
public final class pha implements Runnable {
    public final byte a;
    public final qha b;

    public pha(qha qhaVar, byte b) {
        this.a = b;
        this.b = qhaVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        qha qhaVar = this.b;
        switch (b) {
            case 0:
                String str2 = qhaVar.b.text;
                if (str2 != null && str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = ag6.M0(2131754704, null);
                } else {
                    str = ag6.M0(2131751062, null) + "\n" + qhaVar.b.text;
                }
                rj.r0(qhaVar.c, ag6.M0(2131753879, null), str, null);
                return;
            default:
                rj.r0(qhaVar.c, ag6.M0(2131753879, null), ag6.M0(2131751062, null), null);
                return;
        }
    }
}
