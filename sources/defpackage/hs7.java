package defpackage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class hs7 extends fw5 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override
    public final rp6 b() {
        int i;
        this.d++;
        rp6 rp6Var = (rp6) this.b.d;
        if (rp6Var instanceof uub) {
            uub uubVar = (uub) rp6Var;
            if (uubVar.g.endsWith(" ")) {
                String str = uubVar.g;
                Matcher matcher = e.matcher(str);
                if (matcher.find()) {
                    i = matcher.end() - matcher.start();
                } else {
                    i = 0;
                }
                if (i > 0) {
                    uubVar.g = zu2.l(i, 0, str);
                }
                if (i >= 2) {
                    return new p54((byte) 1);
                }
                return new p54((byte) 2);
            }
        }
        return new p54((byte) 2);
    }

    @Override
    public final char c() {
        return '\n';
    }
}
