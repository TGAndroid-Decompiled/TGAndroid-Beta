package defpackage;
public final class fa6 implements Runnable {
    public final byte a;
    public final na6 b;
    public final String c;

    public fa6(na6 na6Var, String str, byte b) {
        this.a = b;
        this.b = na6Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        na6 na6Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    na6Var.x("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    na6Var.x("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    na6Var.x("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    na6Var.x("fingerprintRow");
                    return;
                }
                return;
            case 1:
                na6Var.w(str);
                return;
            case 2:
                if ("disable".equalsIgnoreCase(str)) {
                    na6Var.x("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    na6Var.x("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    na6Var.x("emailRow");
                    return;
                }
                return;
            default:
                if (na6Var.a()) {
                    na6Var.w(str);
                    return;
                }
                return;
        }
    }
}
