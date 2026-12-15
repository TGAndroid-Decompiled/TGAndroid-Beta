package defpackage;

import java.io.IOException;
public abstract class p04 {
    public static final q04 a;

    static {
        try {
            a = new q04();
        } catch (IOException e) {
            tu3.f("Unable to open emoji.pack", e);
        }
    }
}
