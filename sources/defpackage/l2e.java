package defpackage;

import java.io.IOException;
public abstract class l2e {
    public static void a(Appendable appendable, char c) {
        try {
            appendable.append(c);
        } catch (IOException e) {
            trb.c(e);
        }
    }
}
