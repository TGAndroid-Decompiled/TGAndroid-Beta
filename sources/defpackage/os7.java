package defpackage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class os7 extends mw5 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override
    public final wp6 b() {
        int i;
        this.d++;
        wp6 wp6Var = (wp6) this.b.d;
        if (wp6Var instanceof rfe) {
            rfe rfeVar = (rfe) wp6Var;
            if (rfeVar.g.endsWith(" ")) {
                String str = rfeVar.g;
                Matcher matcher = e.matcher(str);
                if (matcher.find()) {
                    i = matcher.end() - matcher.start();
                } else {
                    i = 0;
                }
                if (i > 0) {
                    rfeVar.g = du2.n(i, 0, str);
                }
                if (i >= 2) {
                    return new u54((byte) 1);
                }
                return new u54((byte) 2);
            }
        }
        return new u54((byte) 2);
    }

    @Override
    public final char c() {
        return '\n';
    }
}
