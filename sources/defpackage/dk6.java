package defpackage;

import org.telegram.messenger.Utilities;
public final class dk6 implements Runnable {
    public final byte a;
    public final fk6 b;

    public dk6(fk6 fk6Var, byte b) {
        this.a = b;
        this.b = fk6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = 1;
        fk6 fk6Var = this.b;
        switch (b) {
            case 0:
                m7 m7Var = fk6Var.c;
                m7Var.requestFocus();
                String str = fk6Var.L;
                if (str != null && str.length() > 1) {
                    String obj = m7Var.getText().toString();
                    int length = obj.length();
                    int i2 = 0;
                    while (i2 < length && obj.charAt(i2) <= ' ') {
                        i2++;
                    }
                    int length2 = fk6Var.L.length() + i2;
                    if (length2 < 0 || length2 >= obj.length() || obj.charAt(length2) != ' ') {
                        i = 0;
                    }
                    m7Var.setSelection(Utilities.j(length2 + i, obj.length(), 0), m7Var.getText().length());
                    return;
                }
                m7Var.setSelection(0, m7Var.getText().length());
                return;
            case 1:
                fk6Var.p(true);
                return;
            case 2:
                fk6Var.n(false);
                return;
            default:
                m7 m7Var2 = fk6Var.c;
                if (m7Var2 != null) {
                    m7Var2.requestFocus();
                    m7Var2.setSelection(m7Var2.length());
                    pl.G3(m7Var2);
                    return;
                }
                return;
        }
    }
}
