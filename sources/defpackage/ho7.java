package defpackage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class ho7 extends zr5 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override
    public final hl6 b() {
        int i;
        this.d++;
        hl6 hl6Var = (hl6) this.b.d;
        if (hl6Var instanceof nob) {
            nob nobVar = (nob) hl6Var;
            if (nobVar.g.endsWith(" ")) {
                String str = nobVar.g;
                Matcher matcher = e.matcher(str);
                if (matcher.find()) {
                    i = matcher.end() - matcher.start();
                } else {
                    i = 0;
                }
                if (i > 0) {
                    nobVar.g = ls2.m(i, 0, str);
                }
                if (i >= 2) {
                    return new b34((byte) 1);
                }
                return new b34((byte) 2);
            }
        }
        return new b34((byte) 2);
    }

    @Override
    public final char c() {
        return '\n';
    }
}
