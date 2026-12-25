package defpackage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class kz7 extends g26 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override
    public final iw6 b() {
        int i;
        this.d++;
        iw6 iw6Var = (iw6) this.b.d;
        if (iw6Var instanceof u3c) {
            u3c u3cVar = (u3c) iw6Var;
            if (u3cVar.g.endsWith(" ")) {
                String str = u3cVar.g;
                Matcher matcher = e.matcher(str);
                if (matcher.find()) {
                    i = matcher.end() - matcher.start();
                } else {
                    i = 0;
                }
                if (i > 0) {
                    u3cVar.g = yw2.n(i, 0, str);
                }
                if (i >= 2) {
                    return new o94((byte) 1);
                }
                return new o94((byte) 2);
            }
        }
        return new o94((byte) 2);
    }

    @Override
    public final char c() {
        return '\n';
    }
}
