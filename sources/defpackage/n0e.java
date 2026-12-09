package defpackage;

import java.io.IOException;
public abstract class n0e {
    public static void a(Appendable appendable, char c) {
        try {
            appendable.append(c);
        } catch (IOException e) {
            bqb.f(e);
        }
    }
}
