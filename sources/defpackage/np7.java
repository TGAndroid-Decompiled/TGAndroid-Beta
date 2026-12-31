package defpackage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class np7 extends et5 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override
    public final an6 b() {
        int i;
        this.d++;
        an6 an6Var = (an6) this.b.d;
        if (an6Var instanceof pre) {
            pre preVar = (pre) an6Var;
            if (preVar.g.endsWith(" ")) {
                String str = preVar.g;
                Matcher matcher = e.matcher(str);
                if (matcher.find()) {
                    i = matcher.end() - matcher.start();
                } else {
                    i = 0;
                }
                if (i > 0) {
                    preVar.g = os2.n(i, 0, str);
                }
                if (i >= 2) {
                    return new x34((byte) 1);
                }
                return new x34((byte) 2);
            }
        }
        return new x34((byte) 2);
    }

    @Override
    public final char c() {
        return '\n';
    }
}
