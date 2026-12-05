package defpackage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class hq7 extends yt5 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override
    public final jn6 b() {
        int i;
        this.d++;
        jn6 jn6Var = (jn6) this.b.d;
        if (jn6Var instanceof bsb) {
            bsb bsbVar = (bsb) jn6Var;
            if (bsbVar.g.endsWith(" ")) {
                String str = bsbVar.g;
                Matcher matcher = e.matcher(str);
                if (matcher.find()) {
                    i = matcher.end() - matcher.start();
                } else {
                    i = 0;
                }
                if (i > 0) {
                    bsbVar.g = zt2.m(i, 0, str);
                }
                if (i >= 2) {
                    return new t44((byte) 1);
                }
                return new t44((byte) 2);
            }
        }
        return new t44((byte) 2);
    }

    @Override
    public final char c() {
        return '\n';
    }
}
