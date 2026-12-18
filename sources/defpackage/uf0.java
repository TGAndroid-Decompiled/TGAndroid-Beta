package defpackage;

import java.util.regex.Pattern;
public final class uf0 extends d16 {
    public static final Pattern e = vx6.m;

    @Override
    public final bv6 b() {
        int i = this.d + 1;
        this.d = i;
        vx6 vx6Var = this.a;
        vx6Var.g = i;
        if (vx6Var.d() == '\n') {
            j84 j84Var = new j84((byte) 1);
            this.d++;
            return j84Var;
        }
        if (this.d < this.c.length()) {
            String str = this.c;
            int i2 = this.d;
            if (e.matcher(str.substring(i2, i2 + 1)).matches()) {
                String str2 = this.c;
                int i3 = this.d;
                this.a.getClass();
                z2c z2cVar = new z2c(str2.substring(i3, i3 + 1));
                this.d++;
                return z2cVar;
            }
        }
        return e("\\");
    }

    @Override
    public final char c() {
        return '\\';
    }
}
