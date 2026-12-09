package defpackage;
public final class via implements Runnable {
    public final byte a;
    public final wia b;

    public via(wia wiaVar, byte b) {
        this.a = b;
        this.b = wiaVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        wia wiaVar = this.b;
        switch (b) {
            case 0:
                String str2 = wiaVar.b.text;
                if (str2 != null && str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = kh6.M0(2131754704, null);
                } else {
                    str = kh6.M0(2131751063, null) + "\n" + wiaVar.b.text;
                }
                dk.r0(wiaVar.c, kh6.M0(2131753879, null), str, null);
                return;
            default:
                dk.r0(wiaVar.c, kh6.M0(2131753879, null), kh6.M0(2131751063, null), null);
                return;
        }
    }
}
