package defpackage;

import java.util.regex.Pattern;
public final class rg0 extends c26 {
    public static final Pattern e = yy6.m;

    @Override
    public final ew6 b() {
        int i = this.d + 1;
        this.d = i;
        yy6 yy6Var = this.a;
        yy6Var.g = i;
        if (yy6Var.d() == '\n') {
            k94 k94Var = new k94((byte) 1);
            this.d++;
            return k94Var;
        }
        if (this.d < this.c.length()) {
            String str = this.c;
            int i2 = this.d;
            if (e.matcher(str.substring(i2, i2 + 1)).matches()) {
                String str2 = this.c;
                int i3 = this.d;
                this.a.getClass();
                fod fodVar = new fod(str2.substring(i3, i3 + 1));
                this.d++;
                return fodVar;
            }
        }
        return e("\\");
    }

    @Override
    public final char c() {
        return '\\';
    }
}
