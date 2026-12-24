package defpackage;

import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class kf4 implements Runnable {
    public final byte a;
    public final uf4 b;
    public final String c;

    public kf4(uf4 uf4Var, String str, byte b) {
        this.a = b;
        this.b = uf4Var;
        this.c = str;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                uf4 uf4Var = this.b;
                ef4 ef4Var = (ef4) uf4Var.w.remove(this.c);
                if (ef4Var != null && ((ArrayList) ef4Var.f1.d).remove(ef4Var)) {
                    Utilities.d.b(new ue4(ef4Var, (byte) 7));
                    return;
                }
                return;
            default:
                uf4 uf4Var2 = this.b;
                ef4 ef4Var2 = (ef4) uf4Var2.w.remove(this.c);
                if (ef4Var2 != null && ((ArrayList) ef4Var2.f1.d).remove(ef4Var2)) {
                    Utilities.d.b(new ue4(ef4Var2, (byte) 7));
                    return;
                }
                return;
        }
    }
}
