package defpackage;

import java.util.regex.Pattern;
public final class df0 extends fu5 {
    public static final Pattern e = wp6.m;

    @Override
    public final pn6 b() {
        int i = this.d + 1;
        this.d = i;
        wp6 wp6Var = this.a;
        wp6Var.g = i;
        if (wp6Var.d() == '\n') {
            x44 x44Var = new x44((byte) 1);
            this.d++;
            return x44Var;
        }
        if (this.d < this.c.length()) {
            String str = this.c;
            int i2 = this.d;
            if (e.matcher(str.substring(i2, i2 + 1)).matches()) {
                String str2 = this.c;
                int i3 = this.d;
                this.a.getClass();
                isb isbVar = new isb(str2.substring(i3, i3 + 1));
                this.d++;
                return isbVar;
            }
        }
        return e("\\");
    }

    @Override
    public final char c() {
        return '\\';
    }
}
