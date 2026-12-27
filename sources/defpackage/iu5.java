package defpackage;

import java.util.regex.Pattern;
public final class iu5 extends c26 {
    public static final Pattern e = Pattern.compile("^(?:<[A-Za-z][A-Za-z0-9-]*(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))?)*\\s*/?>|</[A-Za-z][A-Za-z0-9-]*\\s*[>]|<!---->|<!--(?:-?[^>-])(?:-?[^-])*-->|[<][?].*?[?][>]|<![A-Z]+\\s+[^>]*>|<!\\[CDATA\\[[\\s\\S]*?\\]\\]>)", 2);

    @Override
    public final ew6 b() {
        String a = a(e);
        if (a != null) {
            go2 go2Var = new go2((byte) 1);
            go2Var.h = a;
            return go2Var;
        }
        return null;
    }

    @Override
    public final char c() {
        return '<';
    }
}
