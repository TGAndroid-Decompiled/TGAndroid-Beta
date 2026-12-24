package defpackage;
public final class dj6 implements Runnable {
    public final byte a;
    public final kj6 b;
    public final String c;

    public dj6(kj6 kj6Var, String str, byte b) {
        this.a = b;
        this.b = kj6Var;
        this.c = str;
    }

    @Override
    public final void run() {
        byte b = this.a;
        String str = this.c;
        kj6 kj6Var = this.b;
        switch (b) {
            case 0:
                if ("disable".equalsIgnoreCase(str)) {
                    kj6Var.y("disablePasscodeRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    kj6Var.y("changePasscodeRow");
                }
                if ("auto-lock".equalsIgnoreCase(str)) {
                    kj6Var.y("autoLockRow");
                }
                if ("fingerprint".equalsIgnoreCase(str)) {
                    kj6Var.y("fingerprintRow");
                    return;
                }
                return;
            case 1:
                if (kj6Var.a()) {
                    kj6Var.x(str);
                    return;
                }
                return;
            case 2:
                if ("disable".equalsIgnoreCase(str)) {
                    kj6Var.y("turnPasswordOffRow");
                }
                if ("change".equalsIgnoreCase(str)) {
                    kj6Var.y("changePasswordRow");
                }
                if ("change-email".equalsIgnoreCase(str)) {
                    kj6Var.y("emailRow");
                    return;
                }
                return;
            default:
                kj6Var.x(str);
                return;
        }
    }
}
