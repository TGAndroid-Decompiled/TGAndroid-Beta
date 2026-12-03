package defpackage;

import android.location.Location;
import org.telegram.messenger.Utilities;
public final class bh6 implements lv2 {
    public final byte a;
    public final ih6 b;

    public bh6(ih6 ih6Var, byte b) {
        this.a = b;
        this.b = ih6Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        ih6 ih6Var = this.b;
        switch (b) {
            case 0:
                ih6Var.m((Location) obj);
                return;
            default:
                Integer num = (Integer) obj;
                ih6Var.getClass();
                int intValue = num.intValue();
                if (intValue != 0) {
                    if (intValue != 1) {
                        if (intValue == 2) {
                            Utilities.d.c(new zg6(ih6Var, (byte) 3));
                            return;
                        }
                        return;
                    }
                    Utilities.d.c(new ch6(ih6Var, num, (byte) 0));
                    return;
                }
                Utilities.d.c(new wgc((byte) 25, ih6Var, true));
                return;
        }
    }
}
