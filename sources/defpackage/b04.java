package defpackage;

import java.io.IOException;
public abstract class b04 {
    public static final c04 a;

    static {
        try {
            a = new c04();
        } catch (IOException e) {
            fu3.e("Unable to open emoji.pack", e);
        }
    }
}
