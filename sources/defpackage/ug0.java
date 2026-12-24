package defpackage;

import java.util.regex.Pattern;
public final class ug0 extends k26 {
    public static final Pattern e = fz6.m;

    @Override
    public final lw6 b() {
        int i = this.d + 1;
        this.d = i;
        fz6 fz6Var = this.a;
        fz6Var.g = i;
        if (fz6Var.d() == '\n') {
            q94 q94Var = new q94((byte) 1);
            this.d++;
            return q94Var;
        }
        if (this.d < this.c.length()) {
            String str = this.c;
            int i2 = this.d;
            if (e.matcher(str.substring(i2, i2 + 1)).matches()) {
                String str2 = this.c;
                int i3 = this.d;
                this.a.getClass();
                a5c a5cVar = new a5c(str2.substring(i3, i3 + 1));
                this.d++;
                return a5cVar;
            }
        }
        return e("\\");
    }

    @Override
    public final char c() {
        return '\\';
    }
}
