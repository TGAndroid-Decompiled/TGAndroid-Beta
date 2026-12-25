package defpackage;

import java.io.IOException;
public abstract class s44 {
    public static final t44 a;

    static {
        try {
            a = new t44();
        } catch (IOException e) {
            fv3.f("Unable to open emoji.pack", e);
        }
    }
}
