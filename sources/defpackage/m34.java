package defpackage;

import java.io.IOException;
public abstract class m34 {
    public static final n34 a;

    static {
        try {
            a = new n34();
        } catch (IOException e) {
            au3.f("Unable to open emoji.pack", e);
        }
    }
}
