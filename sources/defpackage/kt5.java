package defpackage;

import java.util.regex.Pattern;
public final class kt5 extends d16 {
    public static final Pattern e = Pattern.compile("^(?:<[A-Za-z][A-Za-z0-9-]*(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))?)*\\s*/?>|</[A-Za-z][A-Za-z0-9-]*\\s*[>]|<!---->|<!--(?:-?[^>-])(?:-?[^-])*-->|[<][?].*?[?][>]|<![A-Z]+\\s+[^>]*>|<!\\[CDATA\\[[\\s\\S]*?\\]\\]>)", 2);

    @Override
    public final bv6 b() {
        String a = a(e);
        if (a != null) {
            ln2 ln2Var = new ln2((byte) 1);
            ln2Var.h = a;
            return ln2Var;
        }
        return null;
    }

    @Override
    public final char c() {
        return '<';
    }
}
