package defpackage;

import java.util.regex.Pattern;
public final class jf0 extends sw5 {
    public static final Pattern e = dt6.m;

    @Override
    public final jq6 b() {
        int i = this.d + 1;
        this.d = i;
        dt6 dt6Var = this.a;
        dt6Var.g = i;
        if (dt6Var.d() == '\n') {
            o54 o54Var = new o54((byte) 1);
            this.d++;
            return o54Var;
        }
        if (this.d < this.c.length()) {
            String str = this.c;
            int i2 = this.d;
            if (e.matcher(str.substring(i2, i2 + 1)).matches()) {
                String str2 = this.c;
                int i3 = this.d;
                this.a.getClass();
                exb exbVar = new exb(str2.substring(i3, i3 + 1));
                this.d++;
                return exbVar;
            }
        }
        return e("\\");
    }

    @Override
    public final char c() {
        return '\\';
    }
}
