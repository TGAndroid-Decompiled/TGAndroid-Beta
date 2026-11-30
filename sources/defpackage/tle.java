package defpackage;

import java.io.IOException;
public abstract class tle {
    public static void a(t73 t73Var) {
        if (t73Var != null) {
            try {
                t73Var.close();
            } catch (IOException unused) {
            }
        }
    }
}
