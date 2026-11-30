package defpackage;
public final class oea implements Runnable {
    public final byte a;
    public final pea b;

    public oea(pea peaVar, byte b) {
        this.a = b;
        this.b = peaVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        pea peaVar = this.b;
        switch (b) {
            case 0:
                String str2 = peaVar.b.text;
                if (str2 != null && str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = xd6.M0(2131754704, null);
                } else {
                    str = xd6.M0(2131751062, null) + "\n" + peaVar.b.text;
                }
                jj.r0(peaVar.c, xd6.M0(2131753879, null), str, null);
                return;
            default:
                jj.r0(peaVar.c, xd6.M0(2131753879, null), xd6.M0(2131751062, null), null);
                return;
        }
    }
}
