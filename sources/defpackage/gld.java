package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.regex.Pattern;
public abstract class gld {
    public static final Pattern a = Pattern.compile("^NOTE([ \t].*)?$");

    public static boolean a(jd8 jd8Var) {
        String n = jd8Var.n(StandardCharsets.UTF_8);
        if (n != null && n.startsWith("WEBVTT")) {
            return true;
        }
        return false;
    }

    public static float b(String str) {
        if (str.endsWith("%")) {
            return Float.parseFloat(str.substring(0, str.length() - 1)) / 100.0f;
        }
        throw new NumberFormatException("Percentages must end with %");
    }

    public static long c(String str) {
        String str2 = ovc.a;
        String[] split = str.split("\\.", 2);
        long j = 0;
        for (String str3 : split[0].split(":", -1)) {
            j = (j * 60) + Long.parseLong(str3);
        }
        long j2 = j * 1000;
        if (split.length == 2) {
            String trim = split[1].trim();
            if (trim.length() == 3) {
                j2 += Long.parseLong(trim);
            } else {
                nn6.k("Expected 3 decimal places, got: ".concat(trim));
                return 0L;
            }
        }
        return j2 * 1000;
    }

    public static void d(jd8 jd8Var) {
        int i = jd8Var.b;
        if (a(jd8Var)) {
            return;
        }
        jd8Var.N(i);
        throw md8.a("Expected WEBVTT. Got " + jd8Var.n(StandardCharsets.UTF_8), null);
    }
}
