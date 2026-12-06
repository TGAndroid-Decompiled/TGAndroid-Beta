package defpackage;

import java.io.IOException;
public abstract class uzd {
    public static void a(Appendable appendable, char c) {
        try {
            appendable.append(c);
        } catch (IOException e) {
            fpb.d(e);
        }
    }
}
