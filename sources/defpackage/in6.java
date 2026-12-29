package defpackage;

import org.telegram.messenger.Utilities;
public final class in6 implements Runnable {
    public final byte a;
    public final mn6 b;

    public in6(mn6 mn6Var, byte b) {
        this.a = b;
        this.b = mn6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 1;
        mn6 mn6Var = this.b;
        switch (b) {
            case 0:
                l7 l7Var = mn6Var.c;
                l7Var.requestFocus();
                String str = mn6Var.O;
                if (str != null && str.length() > 1) {
                    String obj = l7Var.getText().toString();
                    int length = obj.length();
                    int i2 = 0;
                    while (i2 < length && obj.charAt(i2) <= ' ') {
                        i2++;
                    }
                    int length2 = mn6Var.O.length() + i2;
                    if (length2 < 0 || length2 >= obj.length() || obj.charAt(length2) != ' ') {
                        i = 0;
                    }
                    l7Var.setSelection(Utilities.j(length2 + i, obj.length(), 0), l7Var.getText().length());
                    return;
                }
                l7Var.setSelection(0, l7Var.getText().length());
                return;
            case 1:
                mn6Var.q(true);
                return;
            case 2:
                mn6Var.n(false);
                return;
            default:
                l7 l7Var2 = mn6Var.c;
                if (l7Var2 != null) {
                    l7Var2.requestFocus();
                    l7Var2.setSelection(l7Var2.length());
                    nm.J3(l7Var2);
                    return;
                }
                return;
        }
    }
}
