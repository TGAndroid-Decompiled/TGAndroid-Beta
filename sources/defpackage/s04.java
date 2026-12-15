package defpackage;

import java.io.IOException;
public abstract class s04 {
    public static final t04 a;

    static {
        try {
            a = new t04();
        } catch (IOException e) {
            wu3.f("Unable to open emoji.pack", e);
        }
    }
}
