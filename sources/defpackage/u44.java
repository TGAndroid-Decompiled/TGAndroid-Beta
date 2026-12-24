package defpackage;

import java.io.IOException;
public abstract class u44 {
    public static final v44 a;

    static {
        try {
            a = new v44();
        } catch (IOException e) {
            hv3.f("Unable to open emoji.pack", e);
        }
    }
}
