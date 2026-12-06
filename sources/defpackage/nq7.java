package defpackage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class nq7 extends fu5 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override
    public final pn6 b() {
        int i;
        this.d++;
        pn6 pn6Var = (pn6) this.b.d;
        if (pn6Var instanceof isb) {
            isb isbVar = (isb) pn6Var;
            if (isbVar.g.endsWith(" ")) {
                String str = isbVar.g;
                Matcher matcher = e.matcher(str);
                if (matcher.find()) {
                    i = matcher.end() - matcher.start();
                } else {
                    i = 0;
                }
                if (i > 0) {
                    isbVar.g = gu2.m(i, 0, str);
                }
                if (i >= 2) {
                    return new x44((byte) 1);
                }
                return new x44((byte) 2);
            }
        }
        return new x44((byte) 2);
    }

    @Override
    public final char c() {
        return '\n';
    }
}
