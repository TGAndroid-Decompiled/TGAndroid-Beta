package defpackage;

import java.util.regex.Pattern;
public final class sf0 extends et5 {
    public static final Pattern e = mp6.m;

    @Override
    public final an6 b() {
        int i = this.d + 1;
        this.d = i;
        mp6 mp6Var = this.a;
        mp6Var.g = i;
        if (mp6Var.d() == '\n') {
            x34 x34Var = new x34((byte) 1);
            this.d++;
            return x34Var;
        }
        if (this.d < this.c.length()) {
            String str = this.c;
            int i2 = this.d;
            if (e.matcher(str.substring(i2, i2 + 1)).matches()) {
                String str2 = this.c;
                int i3 = this.d;
                this.a.getClass();
                pre preVar = new pre(str2.substring(i3, i3 + 1));
                this.d++;
                return preVar;
            }
        }
        return e("\\");
    }

    @Override
    public final char c() {
        return '\\';
    }
}
