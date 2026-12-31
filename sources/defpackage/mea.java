package defpackage;

import org.telegram.ui.SessionsActivity;
public final class mea implements Runnable {
    public final byte a;
    public final c27 b;

    public mea(c27 c27Var, byte b) {
        this.a = b;
        this.b = c27Var;
    }

    @Override
    public final void run() {
        String str;
        byte b = this.a;
        c27 c27Var = this.b;
        switch (b) {
            case 0:
                String str2 = ((jxb) c27Var.c).text;
                if (str2 != null && str2.equals("AUTH_TOKEN_EXCEPTION")) {
                    str = rf6.M0(2131754704, null);
                } else {
                    str = rf6.M0(2131751028, null) + "\n" + ((jxb) c27Var.c).text;
                }
                sk.r0((SessionsActivity) c27Var.d, rf6.M0(2131753848, null), str, null);
                return;
            default:
                sk.r0((SessionsActivity) c27Var.d, rf6.M0(2131753848, null), rf6.M0(2131751028, null), null);
                return;
        }
    }
}
