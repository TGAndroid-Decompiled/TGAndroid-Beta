package defpackage;

import java.util.regex.Pattern;
public final class ae0 extends vq5 {
    public static final Pattern e = lm6.m;

    @Override
    public final dk6 b() {
        int i = this.d + 1;
        this.d = i;
        lm6 lm6Var = this.a;
        lm6Var.g = i;
        if (lm6Var.d() == '\n') {
            y24 y24Var = new y24((byte) 1);
            this.d++;
            return y24Var;
        }
        if (this.d < this.c.length()) {
            String str = this.c;
            int i2 = this.d;
            if (e.matcher(str.substring(i2, i2 + 1)).matches()) {
                String str2 = this.c;
                int i3 = this.d;
                this.a.getClass();
                fnb fnbVar = new fnb(str2.substring(i3, i3 + 1));
                this.d++;
                return fnbVar;
            }
        }
        return e("\\");
    }

    @Override
    public final char c() {
        return '\\';
    }
}
