package defpackage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class ao7 extends rr5 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override
    public final yk6 b() {
        int i;
        this.d++;
        yk6 yk6Var = (yk6) this.b.d;
        if (yk6Var instanceof rnb) {
            rnb rnbVar = (rnb) yk6Var;
            if (rnbVar.g.endsWith(" ")) {
                String str = rnbVar.g;
                Matcher matcher = e.matcher(str);
                if (matcher.find()) {
                    i = matcher.end() - matcher.start();
                } else {
                    i = 0;
                }
                if (i > 0) {
                    rnbVar.g = ht2.n(i, 0, str);
                }
                if (i >= 2) {
                    return new u34((byte) 1);
                }
                return new u34((byte) 2);
            }
        }
        return new u34((byte) 2);
    }

    @Override
    public final char c() {
        return '\n';
    }
}
