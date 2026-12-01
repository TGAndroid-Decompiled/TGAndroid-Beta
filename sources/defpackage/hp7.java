package defpackage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class hp7 extends ws5 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override
    public final fm6 b() {
        int i;
        this.d++;
        fm6 fm6Var = (fm6) this.b.d;
        if (fm6Var instanceof tpb) {
            tpb tpbVar = (tpb) fm6Var;
            if (tpbVar.g.endsWith(" ")) {
                String str = tpbVar.g;
                Matcher matcher = e.matcher(str);
                if (matcher.find()) {
                    i = matcher.end() - matcher.start();
                } else {
                    i = 0;
                }
                if (i > 0) {
                    tpbVar.g = et2.m(i, 0, str);
                }
                if (i >= 2) {
                    return new y34((byte) 1);
                }
                return new y34((byte) 2);
            }
        }
        return new y34((byte) 2);
    }

    @Override
    public final char c() {
        return '\n';
    }
}
