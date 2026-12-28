package defpackage;
public final class bja implements Runnable {
    public final byte a;
    public final cja b;

    public bja(cja cjaVar, byte b) {
        this.a = b;
        this.b = cjaVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        cja cjaVar = this.b;
        switch (b) {
            case 0:
                String str2 = cjaVar.b.text;
                if (str2 != null && str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = ki6.M0(2131754704, null);
                } else {
                    str = ki6.M0(2131751028, null) + "\n" + cjaVar.b.text;
                }
                qk.r0(cjaVar.c, ki6.M0(2131753848, null), str, null);
                return;
            default:
                qk.r0(cjaVar.c, ki6.M0(2131753848, null), ki6.M0(2131751028, null), null);
                return;
        }
    }
}
