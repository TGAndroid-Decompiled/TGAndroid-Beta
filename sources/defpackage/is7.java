package defpackage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class is7 extends gw5 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override
    public final sp6 b() {
        int i;
        this.d++;
        sp6 sp6Var = (sp6) this.b.d;
        if (sp6Var instanceof wub) {
            wub wubVar = (wub) sp6Var;
            if (wubVar.g.endsWith(" ")) {
                String str = wubVar.g;
                Matcher matcher = e.matcher(str);
                if (matcher.find()) {
                    i = matcher.end() - matcher.start();
                } else {
                    i = 0;
                }
                if (i > 0) {
                    wubVar.g = zu2.l(i, 0, str);
                }
                if (i >= 2) {
                    return new q54((byte) 1);
                }
                return new q54((byte) 2);
            }
        }
        return new q54((byte) 2);
    }

    @Override
    public final char c() {
        return '\n';
    }
}
