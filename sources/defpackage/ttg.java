package defpackage;

import java.io.IOException;
public abstract class ttg {
    public static void a(Appendable appendable, char c) {
        try {
            appendable.append(c);
        } catch (IOException e) {
            cze.i(e);
        }
    }
}
