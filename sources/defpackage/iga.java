package defpackage;
public final class iga implements Runnable {
    public final byte a;
    public final jga b;

    public iga(jga jgaVar, byte b) {
        this.a = b;
        this.b = jgaVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        jga jgaVar = this.b;
        switch (b) {
            case 0:
                String str2 = jgaVar.b.text;
                if (str2 != null && str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = pf6.M0(2131754704, null);
                } else {
                    str = pf6.M0(2131751062, null) + "\n" + jgaVar.b.text;
                }
                qj.r0(jgaVar.c, pf6.M0(2131753879, null), str, null);
                return;
            default:
                qj.r0(jgaVar.c, pf6.M0(2131753879, null), pf6.M0(2131751062, null), null);
                return;
        }
    }
}
