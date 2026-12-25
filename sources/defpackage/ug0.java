package defpackage;

import java.util.regex.Pattern;
public final class ug0 extends g26 {
    public static final Pattern e = qy6.m;

    @Override
    public final iw6 b() {
        int i = this.d + 1;
        this.d = i;
        qy6 qy6Var = this.a;
        qy6Var.g = i;
        if (qy6Var.d() == '\n') {
            o94 o94Var = new o94((byte) 1);
            this.d++;
            return o94Var;
        }
        if (this.d < this.c.length()) {
            String str = this.c;
            int i2 = this.d;
            if (e.matcher(str.substring(i2, i2 + 1)).matches()) {
                String str2 = this.c;
                int i3 = this.d;
                this.a.getClass();
                u3c u3cVar = new u3c(str2.substring(i3, i3 + 1));
                this.d++;
                return u3cVar;
            }
        }
        return e("\\");
    }

    @Override
    public final char c() {
        return '\\';
    }
}
