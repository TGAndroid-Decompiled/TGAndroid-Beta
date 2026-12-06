package defpackage;

import java.util.regex.Pattern;
public final class pm5 extends fu5 {
    public static final Pattern e = Pattern.compile("^(?:<[A-Za-z][A-Za-z0-9-]*(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))?)*\\s*/?>|</[A-Za-z][A-Za-z0-9-]*\\s*[>]|<!---->|<!--(?:-?[^>-])(?:-?[^-])*-->|[<][?].*?[?][>]|<![A-Z]+\\s+[^>]*>|<!\\[CDATA\\[[\\s\\S]*?\\]\\]>)", 2);

    @Override
    public final pn6 b() {
        String a = a(e);
        if (a != null) {
            sl2 sl2Var = new sl2((byte) 1);
            sl2Var.h = a;
            return sl2Var;
        }
        return null;
    }

    @Override
    public final char c() {
        return '<';
    }
}
