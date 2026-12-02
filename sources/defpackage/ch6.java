package defpackage;

import android.location.Location;
import org.telegram.messenger.Utilities;
public final class ch6 implements lv2 {
    public final byte a;
    public final jh6 b;

    public ch6(jh6 jh6Var, byte b) {
        this.a = b;
        this.b = jh6Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        jh6 jh6Var = this.b;
        switch (b) {
            case 0:
                jh6Var.m((Location) obj);
                return;
            default:
                Integer num = (Integer) obj;
                jh6Var.getClass();
                int intValue = num.intValue();
                if (intValue != 0) {
                    if (intValue != 1) {
                        if (intValue == 2) {
                            Utilities.d.c(new ah6(jh6Var, (byte) 3));
                            return;
                        }
                        return;
                    }
                    Utilities.d.c(new dh6(jh6Var, num, (byte) 0));
                    return;
                }
                Utilities.d.c(new xgc((byte) 25, jh6Var, true));
                return;
        }
    }
}
