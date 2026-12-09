package defpackage;

import java.io.IOException;
public abstract class d04 {
    public static final e04 a;

    static {
        try {
            a = new e04();
        } catch (IOException e) {
            hu3.e("Unable to open emoji.pack", e);
        }
    }
}
