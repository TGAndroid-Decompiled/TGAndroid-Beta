package defpackage;

import java.util.regex.Pattern;
public final class ke0 extends vs5 {
    public static final Pattern e = lo6.m;

    @Override
    public final em6 b() {
        int i = this.d + 1;
        this.d = i;
        lo6 lo6Var = this.a;
        lo6Var.g = i;
        if (lo6Var.d() == '\n') {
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
                vpb vpbVar = new vpb(str2.substring(i3, i3 + 1));
                this.d++;
                return vpbVar;
            }
        }
        return e("\\");
    }

    @Override
    public final char c() {
        return '\\';
    }
}
