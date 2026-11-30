package defpackage;

import java.util.regex.Pattern;
public final class fj5 extends vq5 {
    public static final Pattern e = Pattern.compile("^(?:<[A-Za-z][A-Za-z0-9-]*(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))?)*\\s*/?>|</[A-Za-z][A-Za-z0-9-]*\\s*[>]|<!---->|<!--(?:-?[^>-])(?:-?[^-])*-->|[<][?].*?[?][>]|<![A-Z]+\\s+[^>]*>|<!\\[CDATA\\[[\\s\\S]*?\\]\\]>)", 2);

    @Override
    public final dk6 b() {
        String a = a(e);
        if (a != null) {
            gk2 gk2Var = new gk2((byte) 1);
            gk2Var.h = a;
            return gk2Var;
        }
        return null;
    }

    @Override
    public final char c() {
        return '<';
    }
}
