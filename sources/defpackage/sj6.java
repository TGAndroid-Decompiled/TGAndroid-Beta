package defpackage;

import org.telegram.messenger.Utilities;
public final class sj6 implements Runnable {
    public final byte a;
    public final uj6 b;

    public sj6(uj6 uj6Var, byte b) {
        this.a = b;
        this.b = uj6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 1;
        uj6 uj6Var = this.b;
        switch (b) {
            case 0:
                l7 l7Var = uj6Var.c;
                l7Var.requestFocus();
                String str = uj6Var.L;
                if (str != null && str.length() > 1) {
                    String obj = l7Var.getText().toString();
                    int length = obj.length();
                    int i2 = 0;
                    while (i2 < length && obj.charAt(i2) <= ' ') {
                        i2++;
                    }
                    int length2 = uj6Var.L.length() + i2;
                    if (length2 < 0 || length2 >= obj.length() || obj.charAt(length2) != ' ') {
                        i = 0;
                    }
                    l7Var.setSelection(Utilities.j(length2 + i, obj.length(), 0), l7Var.getText().length());
                    return;
                }
                l7Var.setSelection(0, l7Var.getText().length());
                return;
            case 1:
                uj6Var.p(true);
                return;
            case 2:
                uj6Var.n(false);
                return;
            default:
                l7 l7Var2 = uj6Var.c;
                if (l7Var2 != null) {
                    l7Var2.requestFocus();
                    l7Var2.setSelection(l7Var2.length());
                    ol.F3(l7Var2);
                    return;
                }
                return;
        }
    }
}
