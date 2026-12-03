package defpackage;
public final class hga implements Runnable {
    public final byte a;
    public final iga b;

    public hga(iga igaVar, byte b) {
        this.a = b;
        this.b = igaVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        iga igaVar = this.b;
        switch (b) {
            case 0:
                String str2 = igaVar.b.text;
                if (str2 != null && str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = of6.M0(2131754704, null);
                } else {
                    str = of6.M0(2131751062, null) + "\n" + igaVar.b.text;
                }
                qj.r0(igaVar.c, of6.M0(2131753879, null), str, null);
                return;
            default:
                qj.r0(igaVar.c, of6.M0(2131753879, null), of6.M0(2131751062, null), null);
                return;
        }
    }
}
