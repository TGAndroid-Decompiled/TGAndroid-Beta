package defpackage;

import java.io.IOException;
public abstract class r04 {
    public static final s04 a;

    static {
        try {
            a = new s04();
        } catch (IOException e) {
            vu3.f("Unable to open emoji.pack", e);
        }
    }
}
