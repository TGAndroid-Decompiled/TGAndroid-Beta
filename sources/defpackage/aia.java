package defpackage;
public final class aia implements Runnable {
    public final byte a;
    public final bia b;

    public aia(bia biaVar, byte b) {
        this.a = b;
        this.b = biaVar;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        bia biaVar = this.b;
        switch (b) {
            case 0:
                String str2 = biaVar.b.text;
                if (str2 != null && str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = fg6.M0(2131754704, null);
                } else {
                    str = fg6.M0(2131751063, null) + "\n" + biaVar.b.text;
                }
                xj.r0(biaVar.c, fg6.M0(2131753879, null), str, null);
                return;
            default:
                xj.r0(biaVar.c, fg6.M0(2131753879, null), fg6.M0(2131751063, null), null);
                return;
        }
    }
}
