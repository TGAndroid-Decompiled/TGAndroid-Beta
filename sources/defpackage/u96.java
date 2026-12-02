package defpackage;
public final class u96 implements Runnable {
    public final byte a;
    public final ca6 b;
    public final String c;

    public u96(ca6 ca6Var, String str, byte b) {
        this.a = b;
        this.b = ca6Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        ca6 ca6Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    ca6Var.x("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    ca6Var.x("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    ca6Var.x("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    ca6Var.x("fingerprintRow");
                    return;
                }
                return;
            case 1:
                ca6Var.w(str);
                return;
            case 2:
                if ("disable".equalsIgnoreCase(str)) {
                    ca6Var.x("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    ca6Var.x("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    ca6Var.x("emailRow");
                    return;
                }
                return;
            default:
                if (ca6Var.a()) {
                    ca6Var.w(str);
                    return;
                }
                return;
        }
    }
}
