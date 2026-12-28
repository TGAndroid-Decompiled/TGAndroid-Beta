package defpackage;

import java.io.IOException;
public abstract class m14 {
    public static final n14 a;

    static {
        try {
            a = new n14();
        } catch (IOException e) {
            as3.e("Unable to open emoji.pack", e);
        }
    }
}
