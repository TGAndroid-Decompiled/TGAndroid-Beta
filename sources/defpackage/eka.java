package defpackage;
public final class eka implements Runnable {
    public final byte a;
    public final fka b;

    public eka(fka fkaVar, byte b) {
        this.a = b;
        this.b = fkaVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        fka fkaVar = this.b;
        switch (b) {
            case 0:
                String str2 = fkaVar.b.text;
                if (str2 != null && str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = ki6.M0(2131754704, null);
                } else {
                    str = ki6.M0(2131751064, null) + "\n" + fkaVar.b.text;
                }
                dk.r0(fkaVar.c, ki6.M0(2131753880, null), str, null);
                return;
            default:
                dk.r0(fkaVar.c, ki6.M0(2131753880, null), ki6.M0(2131751064, null), null);
                return;
        }
    }
}
