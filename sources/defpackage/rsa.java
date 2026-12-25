package defpackage;
public final class rsa implements Runnable {
    public final byte a;
    public final ssa b;

    public rsa(ssa ssaVar, byte b) {
        this.a = b;
        this.b = ssaVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        ssa ssaVar = this.b;
        switch (b) {
            case 0:
                String str2 = ssaVar.b.text;
                if (str2 != null && str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = uo6.M0(2131754704, null);
                } else {
                    str = uo6.M0(2131751028, null) + "\n" + ssaVar.b.text;
                }
                el.r0(ssaVar.c, uo6.M0(2131753848, null), str, null);
                return;
            default:
                el.r0(ssaVar.c, uo6.M0(2131753848, null), uo6.M0(2131751028, null), null);
                return;
        }
    }
}
