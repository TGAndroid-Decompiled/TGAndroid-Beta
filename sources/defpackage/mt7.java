package defpackage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class mt7 extends sw5 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override
    public final jq6 b() {
        int i;
        this.d++;
        jq6 jq6Var = (jq6) this.b.d;
        if (jq6Var instanceof exb) {
            exb exbVar = (exb) jq6Var;
            if (exbVar.g.endsWith(" ")) {
                String str = exbVar.g;
                Matcher matcher = e.matcher(str);
                if (matcher.find()) {
                    i = matcher.end() - matcher.start();
                } else {
                    i = 0;
                }
                if (i > 0) {
                    exbVar.g = xu2.l(i, 0, str);
                }
                if (i >= 2) {
                    return new o54((byte) 1);
                }
                return new o54((byte) 2);
            }
        }
        return new o54((byte) 2);
    }

    @Override
    public final char c() {
        return '\n';
    }
}
