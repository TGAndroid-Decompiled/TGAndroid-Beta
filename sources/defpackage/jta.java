package defpackage;
public final class jta implements Runnable {
    public final byte a;
    public final lta b;

    public jta(lta ltaVar, byte b) {
        this.a = b;
        this.b = ltaVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        lta ltaVar = this.b;
        switch (b) {
            case 0:
                String str2 = ltaVar.b.text;
                if (str2 != null && str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = qo6.M0(2131754704, null);
                } else {
                    str = qo6.M0(2131751028, null) + "\n" + ltaVar.b.text;
                }
                dl.r0(ltaVar.c, qo6.M0(2131753848, null), str, null);
                return;
            default:
                dl.r0(ltaVar.c, qo6.M0(2131753848, null), qo6.M0(2131751028, null), null);
                return;
        }
    }
}
