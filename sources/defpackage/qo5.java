package defpackage;

import java.util.regex.Pattern;
public final class qo5 extends gw5 {
    public static final Pattern e = Pattern.compile("^(?:<[A-Za-z][A-Za-z0-9-]*(?:\\s+[a-zA-Z_:][a-zA-Z0-9:._-]*(?:\\s*=\\s*(?:[^\"'=<>`\\x00-\\x20]+|'[^']*'|\"[^\"]*\"))?)*\\s*/?>|</[A-Za-z][A-Za-z0-9-]*\\s*[>]|<!---->|<!--(?:-?[^>-])(?:-?[^-])*-->|[<][?].*?[?][>]|<![A-Z]+\\s+[^>]*>|<!\\[CDATA\\[[\\s\\S]*?\\]\\]>)", 2);

    @Override
    public final sp6 b() {
        String a = a(e);
        if (a != null) {
            im2 im2Var = new im2((byte) 1);
            im2Var.h = a;
            return im2Var;
        }
        return null;
    }

    @Override
    public final char c() {
        return '<';
    }
}
