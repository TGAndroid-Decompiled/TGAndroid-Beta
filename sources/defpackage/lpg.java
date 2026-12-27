package defpackage;

import java.io.IOException;
public abstract class lpg {
    public static void a(ec3 ec3Var) {
        if (ec3Var != null) {
            try {
                ec3Var.close();
            } catch (IOException unused) {
            }
        }
    }
}
