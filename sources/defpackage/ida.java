package defpackage;
public final class ida implements Runnable {
    public final byte a;
    public final jda b;

    public ida(jda jdaVar, byte b) {
        this.a = b;
        this.b = jdaVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        jda jdaVar = this.b;
        switch (b) {
            case 0:
                String str2 = jdaVar.b.text;
                if (str2 != null && str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = sc6.M0(2131754704, null);
                } else {
                    str = sc6.M0(2131751062, null) + "\n" + jdaVar.b.text;
                }
                ij.r0(jdaVar.c, sc6.M0(2131753879, null), str, null);
                return;
            default:
                ij.r0(jdaVar.c, sc6.M0(2131753879, null), sc6.M0(2131751062, null), null);
                return;
        }
    }
}
