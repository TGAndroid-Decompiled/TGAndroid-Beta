package defpackage;

import java.util.regex.Pattern;
public final class jf0 extends dw5 {
    public static final Pattern e = wr6.m;

    @Override
    public final pp6 b() {
        int i = this.d + 1;
        this.d = i;
        wr6 wr6Var = this.a;
        wr6Var.g = i;
        if (wr6Var.d() == '\n') {
            n54 n54Var = new n54((byte) 1);
            this.d++;
            return n54Var;
        }
        if (this.d < this.c.length()) {
            String str = this.c;
            int i2 = this.d;
            if (e.matcher(str.substring(i2, i2 + 1)).matches()) {
                String str2 = this.c;
                int i3 = this.d;
                this.a.getClass();
                nub nubVar = new nub(str2.substring(i3, i3 + 1));
                this.d++;
                return nubVar;
            }
        }
        return e("\\");
    }

    @Override
    public final char c() {
        return '\\';
    }
}
