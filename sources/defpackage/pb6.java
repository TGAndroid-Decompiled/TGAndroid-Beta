package defpackage;
public final class pb6 implements Runnable {
    public final byte a;
    public final wb6 b;
    public final String c;

    public pb6(wb6 wb6Var, String str, byte b) {
        this.a = b;
        this.b = wb6Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        wb6 wb6Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    wb6Var.y("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    wb6Var.y("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    wb6Var.y("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    wb6Var.y("fingerprintRow");
                    return;
                }
                return;
            case 1:
                if (wb6Var.a()) {
                    wb6Var.x(str);
                    return;
                }
                return;
            case 2:
                if ("disable".equalsIgnoreCase(str)) {
                    wb6Var.y("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    wb6Var.y("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    wb6Var.y("emailRow");
                    return;
                }
                return;
            default:
                wb6Var.x(str);
                return;
        }
    }
}
