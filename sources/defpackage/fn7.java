package defpackage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class fn7 extends vq5 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override
    public final dk6 b() {
        int i;
        this.d++;
        dk6 dk6Var = (dk6) this.b.d;
        if (dk6Var instanceof fnb) {
            fnb fnbVar = (fnb) dk6Var;
            if (fnbVar.g.endsWith(" ")) {
                String str = fnbVar.g;
                Matcher matcher = e.matcher(str);
                if (matcher.find()) {
                    i = matcher.end() - matcher.start();
                } else {
                    i = 0;
                }
                if (i > 0) {
                    fnbVar.g = ks2.n(i, 0, str);
                }
                if (i >= 2) {
                    return new y24((byte) 1);
                }
                return new y24((byte) 2);
            }
        }
        return new y24((byte) 2);
    }

    @Override
    public final char c() {
        return '\n';
    }
}
