package defpackage;

import java.util.regex.Pattern;
public final class bt6 extends ow5 {
    public static final Pattern e = Pattern.compile("\\$([^\\s\\$][^\\$]*?)(?<!\\s)\\$(?![0-9])");

    @Override
    public final rq6 b() {
        String a = a(e);
        if (a == null) {
            return null;
        }
        ?? rq6Var = new rq6();
        rq6Var.g = eu2.n(1, 1, a);
        return rq6Var;
    }

    @Override
    public final char c() {
        return '$';
    }
}
