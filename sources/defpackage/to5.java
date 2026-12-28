package defpackage;

import java.util.regex.Pattern;
public final class to5 extends mw5 {
    public static final Pattern e = Pattern.compile("^(?:<[A-Za-z][A-Za-z0-9-]*(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))?)*\\s*/?>|</[A-Za-z][A-Za-z0-9-]*\\s*[>]|<!---->|<!--(?:-?[^>-])(?:-?[^-])*-->|[<][?].*?[?][>]|<![A-Z]+\\s+[^>]*>|<!\\[CDATA\\[[\\s\\S]*?\\]\\]>)", 2);

    @Override
    public final wp6 b() {
        String a = a(e);
        if (a != null) {
            rl2 rl2Var = new rl2((byte) 1);
            rl2Var.h = a;
            return rl2Var;
        }
        return null;
    }

    @Override
    public final char c() {
        return '<';
    }
}
