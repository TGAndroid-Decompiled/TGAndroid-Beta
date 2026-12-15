package defpackage;

import java.io.IOException;
public abstract class j2e {
    public static void a(Appendable appendable, char c) {
        try {
            appendable.append(c);
        } catch (IOException e) {
            prb.c(e);
        }
    }
}
