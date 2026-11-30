package defpackage;

import java.util.regex.Pattern;
public final class ae0 extends zr5 {
    public static final Pattern e = on6.m;

    @Override
    public final hl6 b() {
        int i = this.d + 1;
        this.d = i;
        on6 on6Var = this.a;
        on6Var.g = i;
        if (on6Var.d() == '\n') {
            b34 b34Var = new b34((byte) 1);
            this.d++;
            return b34Var;
        }
        if (this.d < this.c.length()) {
            String str = this.c;
            int i2 = this.d;
            if (e.matcher(str.substring(i2, i2 + 1)).matches()) {
                String str2 = this.c;
                int i3 = this.d;
                this.a.getClass();
                nob nobVar = new nob(str2.substring(i3, i3 + 1));
                this.d++;
                return nobVar;
            }
        }
        return e("\\");
    }

    @Override
    public final char c() {
        return '\\';
    }
}
