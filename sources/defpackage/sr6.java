package defpackage;

import org.telegram.messenger.Utilities;
public final class sr6 implements Runnable {
    public final byte a;
    public final ur6 b;

    public sr6(ur6 ur6Var, byte b) {
        this.a = b;
        this.b = ur6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 1;
        ur6 ur6Var = this.b;
        switch (b) {
            case 0:
                n7 n7Var = ur6Var.c;
                n7Var.requestFocus();
                String str = ur6Var.O;
                if (str != null && str.length() > 1) {
                    String obj = n7Var.getText().toString();
                    int length = obj.length();
                    int i2 = 0;
                    while (i2 < length && obj.charAt(i2) <= ' ') {
                        i2++;
                    }
                    int length2 = ur6Var.O.length() + i2;
                    if (length2 < 0 || length2 >= obj.length() || obj.charAt(length2) != ' ') {
                        i = 0;
                    }
                    n7Var.setSelection(Utilities.j(length2 + i, obj.length(), 0), n7Var.getText().length());
                    return;
                }
                n7Var.setSelection(0, n7Var.getText().length());
                return;
            case 1:
                ur6Var.p(true);
                return;
            case 2:
                ur6Var.n(false);
                return;
            default:
                n7 n7Var2 = ur6Var.c;
                if (n7Var2 != null) {
                    n7Var2.requestFocus();
                    n7Var2.setSelection(n7Var2.length());
                    cm.H3(n7Var2);
                    return;
                }
                return;
        }
    }
}
