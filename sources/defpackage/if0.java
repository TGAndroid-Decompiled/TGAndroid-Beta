package defpackage;

import java.util.regex.Pattern;
public final class if0 extends iv5 {
    public static final Pattern e = cr6.m;

    @Override
    public final uo6 b() {
        int i = this.d + 1;
        this.d = i;
        cr6 cr6Var = this.a;
        cr6Var.g = i;
        if (cr6Var.d() == '\n') {
            z44 z44Var = new z44((byte) 1);
            this.d++;
            return z44Var;
        }
        if (this.d < this.c.length()) {
            String str = this.c;
            int i2 = this.d;
            if (e.matcher(str.substring(i2, i2 + 1)).matches()) {
                String str2 = this.c;
                int i3 = this.d;
                this.a.getClass();
                zsb zsbVar = new zsb(str2.substring(i3, i3 + 1));
                this.d++;
                return zsbVar;
            }
        }
        return e("\\");
    }

    @Override
    public final char c() {
        return '\\';
    }
}
