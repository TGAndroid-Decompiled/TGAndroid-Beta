package defpackage;

import java.util.regex.Pattern;
public final class jm5 extends yt5 {
    public static final Pattern e = Pattern.compile("^(?:<[A-Za-z][A-Za-z0-9-]*(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))?)*\\s*/?>|</[A-Za-z][A-Za-z0-9-]*\\s*[>]|<!---->|<!--(?:-?[^>-])(?:-?[^-])*-->|[<][?].*?[?][>]|<![A-Z]+\\s+[^>]*>|<!\\[CDATA\\[[\\s\\S]*?\\]\\]>)", 2);

    @Override
    public final jn6 b() {
        String a = a(e);
        if (a != null) {
            nl2 nl2Var = new nl2((byte) 1);
            nl2Var.h = a;
            return nl2Var;
        }
        return null;
    }

    @Override
    public final char c() {
        return '<';
    }
}
