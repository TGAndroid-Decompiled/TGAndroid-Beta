package defpackage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class es7 extends dw5 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override
    public final pp6 b() {
        int i;
        this.d++;
        pp6 pp6Var = (pp6) this.b.d;
        if (pp6Var instanceof nub) {
            nub nubVar = (nub) pp6Var;
            if (nubVar.g.endsWith(" ")) {
                String str = nubVar.g;
                Matcher matcher = e.matcher(str);
                if (matcher.find()) {
                    i = matcher.end() - matcher.start();
                } else {
                    i = 0;
                }
                if (i > 0) {
                    nubVar.g = zu2.l(i, 0, str);
                }
                if (i >= 2) {
                    return new n54((byte) 1);
                }
                return new n54((byte) 2);
            }
        }
        return new n54((byte) 2);
    }

    @Override
    public final char c() {
        return '\n';
    }
}
