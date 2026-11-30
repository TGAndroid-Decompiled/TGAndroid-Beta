package defpackage;
public final class d86 implements Runnable {
    public final byte a;
    public final k86 b;
    public final String c;

    public d86(k86 k86Var, String str, byte b) {
        this.a = b;
        this.b = k86Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        k86 k86Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    k86Var.x("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    k86Var.x("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    k86Var.x("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    k86Var.x("fingerprintRow");
                    return;
                }
                return;
            case 1:
                k86Var.w(str);
                return;
            case 2:
                if ("disable".equalsIgnoreCase(str)) {
                    k86Var.x("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    k86Var.x("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    k86Var.x("emailRow");
                    return;
                }
                return;
            default:
                if (k86Var.a()) {
                    k86Var.w(str);
                    return;
                }
                return;
        }
    }
}
