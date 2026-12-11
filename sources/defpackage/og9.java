package defpackage;

import java.io.Serializable;
import java.util.regex.Pattern;
public final class og9 implements Serializable {
    public final Pattern a;

    public og9(String str) {
        Pattern compile = Pattern.compile(str);
        compile.getClass();
        this.a = compile;
    }

    public final String toString() {
        String pattern = this.a.toString();
        pattern.getClass();
        return pattern;
    }
}
