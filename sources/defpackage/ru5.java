package defpackage;

import java.util.regex.Pattern;
public final class ru5 extends k26 {
    public static final Pattern e = Pattern.compile("^(?:<[A-Za-z][A-Za-z0-9-]*(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))?)*\\s*/?>|</[A-Za-z][A-Za-z0-9-]*\\s*[>]|<!---->|<!--(?:-?[^>-])(?:-?[^-])*-->|[<][?].*?[?][>]|<![A-Z]+\\s+[^>]*>|<!\\[CDATA\\[[\\s\\S]*?\\]\\]>)", 2);

    @Override
    public final lw6 b() {
        String a = a(e);
        if (a != null) {
            oo2 oo2Var = new oo2((byte) 1);
            oo2Var.h = a;
            return oo2Var;
        }
        return null;
    }

    @Override
    public final char c() {
        return '<';
    }
}
