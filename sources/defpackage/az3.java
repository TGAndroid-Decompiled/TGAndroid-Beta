package defpackage;

import java.io.IOException;
public abstract class az3 {
    public static final bz3 a;

    static {
        try {
            a = new bz3();
        } catch (IOException e) {
            et3.f("Unable to open emoji.pack", e);
        }
    }
}
