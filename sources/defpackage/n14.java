package defpackage;

import java.io.IOException;
public abstract class n14 {
    public static final o14 a;

    static {
        try {
            a = new o14();
        } catch (IOException e) {
            bs3.e("Unable to open emoji.pack", e);
        }
    }
}
