package defpackage;

import java.io.IOException;
public abstract class mud {
    public static void a(Appendable appendable, char c) {
        try {
            appendable.append(c);
        } catch (IOException e) {
            okb.i(e);
        }
    }
}
