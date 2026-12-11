package defpackage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class ir7 extends iv5 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override
    public final uo6 b() {
        int i;
        this.d++;
        uo6 uo6Var = (uo6) this.b.d;
        if (uo6Var instanceof zsb) {
            zsb zsbVar = (zsb) uo6Var;
            if (zsbVar.g.endsWith(" ")) {
                String str = zsbVar.g;
                Matcher matcher = e.matcher(str);
                if (matcher.find()) {
                    i = matcher.end() - matcher.start();
                } else {
                    i = 0;
                }
                if (i > 0) {
                    zsbVar.g = ku2.m(i, 0, str);
                }
                if (i >= 2) {
                    return new z44((byte) 1);
                }
                return new z44((byte) 2);
            }
        }
        return new z44((byte) 2);
    }

    @Override
    public final char c() {
        return '\n';
    }
}
