package defpackage;

import java.io.IOException;
public abstract class qzd {
    public static void a(Appendable appendable, char c) {
        try {
            appendable.append(c);
        } catch (IOException e) {
            xob.d(e);
        }
    }
}
