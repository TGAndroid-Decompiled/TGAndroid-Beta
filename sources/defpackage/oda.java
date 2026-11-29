package defpackage;
public final class oda implements Runnable {
    public final byte a;
    public final pda b;

    public oda(pda pdaVar, byte b) {
        this.a = b;
        this.b = pdaVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        pda pdaVar = this.b;
        switch (b) {
            case 0:
                String str2 = pdaVar.b.text;
                if (str2 != null && str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = nd6.M0(2131754704, null);
                } else {
                    str = nd6.M0(2131751038, null) + "\n" + pdaVar.b.text;
                }
                jk.r0(pdaVar.c, nd6.M0(2131753855, null), str, null);
                return;
            default:
                jk.r0(pdaVar.c, nd6.M0(2131753855, null), nd6.M0(2131751038, null), null);
                return;
        }
    }
}
