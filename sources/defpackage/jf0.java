package defpackage;

import java.util.regex.Pattern;
public final class jf0 extends fw5 {
    public static final Pattern e = yr6.m;

    @Override
    public final rp6 b() {
        int i = this.d + 1;
        this.d = i;
        yr6 yr6Var = this.a;
        yr6Var.g = i;
        if (yr6Var.d() == '\n') {
            p54 p54Var = new p54((byte) 1);
            this.d++;
            return p54Var;
        }
        if (this.d < this.c.length()) {
            String str = this.c;
            int i2 = this.d;
            if (e.matcher(str.substring(i2, i2 + 1)).matches()) {
                String str2 = this.c;
                int i3 = this.d;
                this.a.getClass();
                uub uubVar = new uub(str2.substring(i3, i3 + 1));
                this.d++;
                return uubVar;
            }
        }
        return e("\\");
    }

    @Override
    public final char c() {
        return '\\';
    }
}
