package defpackage;

import org.telegram.messenger.Utilities;
public final class lm6 implements Runnable {
    public final byte a;
    public final nm6 b;

    public lm6(nm6 nm6Var, byte b) {
        this.a = b;
        this.b = nm6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 1;
        nm6 nm6Var = this.b;
        switch (b) {
            case 0:
                n7 n7Var = nm6Var.c;
                n7Var.requestFocus();
                String str = nm6Var.L;
                if (str != null && str.length() > 1) {
                    String obj = n7Var.getText().toString();
                    int length = obj.length();
                    int i2 = 0;
                    while (i2 < length && obj.charAt(i2) <= ' ') {
                        i2++;
                    }
                    int length2 = nm6Var.L.length() + i2;
                    if (length2 < 0 || length2 >= obj.length() || obj.charAt(length2) != ' ') {
                        i = 0;
                    }
                    n7Var.setSelection(Utilities.j(length2 + i, obj.length(), 0), n7Var.getText().length());
                    return;
                }
                n7Var.setSelection(0, n7Var.getText().length());
                return;
            case 1:
                nm6Var.p(true);
                return;
            case 2:
                nm6Var.n(false);
                return;
            default:
                n7 n7Var2 = nm6Var.c;
                if (n7Var2 != null) {
                    n7Var2.requestFocus();
                    n7Var2.setSelection(n7Var2.length());
                    bm.H3(n7Var2);
                    return;
                }
                return;
        }
    }
}
