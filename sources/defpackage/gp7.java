package defpackage;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
public final class gp7 extends vs5 {
    public static final Pattern e = Pattern.compile(" *$");

    @Override
    public final em6 b() {
        int i;
        this.d++;
        em6 em6Var = (em6) this.b.d;
        if (em6Var instanceof qpb) {
            qpb qpbVar = (qpb) em6Var;
            if (qpbVar.g.endsWith(" ")) {
                String str = qpbVar.g;
                Matcher matcher = e.matcher(str);
                if (matcher.find()) {
                    i = matcher.end() - matcher.start();
                } else {
                    i = 0;
                }
                if (i > 0) {
                    qpbVar.g = et2.m(i, 0, str);
                }
                if (i >= 2) {
                    return new x34((byte) 1);
                }
                return new x34((byte) 2);
            }
        }
        return new x34((byte) 2);
    }

    @Override
    public final char c() {
        return '\n';
    }
}
