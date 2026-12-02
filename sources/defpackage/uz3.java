package defpackage;

import java.io.IOException;
public abstract class uz3 {
    public static final vz3 a;

    static {
        try {
            a = new vz3();
        } catch (IOException e) {
            xt3.f("Unable to open emoji.pack", e);
        }
    }
}
