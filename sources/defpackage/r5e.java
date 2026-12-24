package defpackage;

import java.io.IOException;
public abstract class r5e {
    public static void a(Appendable appendable, char c) {
        try {
            appendable.append(c);
        } catch (IOException e) {
            cub.c(e);
        }
    }
}
