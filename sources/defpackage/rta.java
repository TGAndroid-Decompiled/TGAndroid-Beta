package defpackage;
public final class rta implements Runnable {
    public final byte a;
    public final tta b;

    public rta(tta ttaVar, byte b) {
        this.a = b;
        this.b = ttaVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        tta ttaVar = this.b;
        switch (b) {
            case 0:
                String str2 = ttaVar.b.text;
                if (str2 != null && str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = xo6.M0(2131754704, null);
                } else {
                    str = xo6.M0(2131751028, null) + "\n" + ttaVar.b.text;
                }
                el.r0(ttaVar.c, xo6.M0(2131753848, null), str, null);
                return;
            default:
                el.r0(ttaVar.c, xo6.M0(2131753848, null), xo6.M0(2131751028, null), null);
                return;
        }
    }
}
