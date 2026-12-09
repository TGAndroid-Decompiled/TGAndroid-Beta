package defpackage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class vr7 extends jv5 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override
    public final vo6 b() {
        int i;
        this.d++;
        vo6 vo6Var = (vo6) this.b.d;
        if (vo6Var instanceof etb) {
            etb etbVar = (etb) vo6Var;
            if (etbVar.g.endsWith(" ")) {
                String str = etbVar.g;
                Matcher matcher = e.matcher(str);
                if (matcher.find()) {
                    i = matcher.end() - matcher.start();
                } else {
                    i = 0;
                }
                if (i > 0) {
                    etbVar.g = lu2.m(i, 0, str);
                }
                if (i >= 2) {
                    return new b54((byte) 1);
                }
                return new b54((byte) 2);
            }
        }
        return new b54((byte) 2);
    }

    @Override
    public final char c() {
        return '\n';
    }
}
