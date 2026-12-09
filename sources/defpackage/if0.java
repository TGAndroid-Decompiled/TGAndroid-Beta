package defpackage;

import java.util.regex.Pattern;
public final class if0 extends jv5 {
    public static final Pattern e = dr6.m;

    @Override
    public final vo6 b() {
        int i = this.d + 1;
        this.d = i;
        dr6 dr6Var = this.a;
        dr6Var.g = i;
        if (dr6Var.d() == '\n') {
            b54 b54Var = new b54((byte) 1);
            this.d++;
            return b54Var;
        }
        if (this.d < this.c.length()) {
            String str = this.c;
            int i2 = this.d;
            if (e.matcher(str.substring(i2, i2 + 1)).matches()) {
                String str2 = this.c;
                int i3 = this.d;
                this.a.getClass();
                etb etbVar = new etb(str2.substring(i3, i3 + 1));
                this.d++;
                return etbVar;
            }
        }
        return e("\\");
    }

    @Override
    public final char c() {
        return '\\';
    }
}
