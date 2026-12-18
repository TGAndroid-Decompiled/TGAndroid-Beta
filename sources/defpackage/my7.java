package defpackage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class my7 extends d16 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override
    public final bv6 b() {
        int i;
        this.d++;
        bv6 bv6Var = (bv6) this.b.d;
        if (bv6Var instanceof z2c) {
            z2c z2cVar = (z2c) bv6Var;
            if (z2cVar.g.endsWith(" ")) {
                String str = z2cVar.g;
                Matcher matcher = e.matcher(str);
                if (matcher.find()) {
                    i = matcher.end() - matcher.start();
                } else {
                    i = 0;
                }
                if (i > 0) {
                    z2cVar.g = xv2.n(i, 0, str);
                }
                if (i >= 2) {
                    return new j84((byte) 1);
                }
                return new j84((byte) 2);
            }
        }
        return new j84((byte) 2);
    }

    @Override
    public final char c() {
        return '\n';
    }
}
