package defpackage;
public final class u76 implements Runnable {
    public final byte a;
    public final c86 b;
    public final String c;

    public u76(c86 c86Var, String str, byte b) {
        this.a = b;
        this.b = c86Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        c86 c86Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    c86Var.x("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    c86Var.x("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    c86Var.x("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    c86Var.x("fingerprintRow");
                    return;
                }
                return;
            case 1:
                c86Var.w(str);
                return;
            case 2:
                if ("disable".equalsIgnoreCase(str)) {
                    c86Var.x("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    c86Var.x("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    c86Var.x("emailRow");
                    return;
                }
                return;
            default:
                if (c86Var.a()) {
                    c86Var.w(str);
                    return;
                }
                return;
        }
    }
}
