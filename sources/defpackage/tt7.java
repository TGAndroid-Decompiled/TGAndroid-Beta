package defpackage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class tt7 extends ow5 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override
    public final rq6 b() {
        int i;
        this.d++;
        rq6 rq6Var = (rq6) this.b.d;
        if (rq6Var instanceof nie) {
            nie nieVar = (nie) rq6Var;
            if (nieVar.g.endsWith(" ")) {
                String str = nieVar.g;
                Matcher matcher = e.matcher(str);
                if (matcher.find()) {
                    i = matcher.end() - matcher.start();
                } else {
                    i = 0;
                }
                if (i > 0) {
                    nieVar.g = eu2.n(i, 0, str);
                }
                if (i >= 2) {
                    return new v54((byte) 1);
                }
                return new v54((byte) 2);
            }
        }
        return new v54((byte) 2);
    }

    @Override
    public final char c() {
        return '\n';
    }
}
