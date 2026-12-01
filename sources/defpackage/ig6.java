package defpackage;

import android.location.Location;
import org.telegram.messenger.Utilities;
public final class ig6 implements su2 {
    public final byte a;
    public final pg6 b;

    public ig6(pg6 pg6Var, byte b) {
        this.a = b;
        this.b = pg6Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        pg6 pg6Var = this.b;
        switch (b) {
            case 0:
                pg6Var.m((Location) obj);
                return;
            default:
                Integer num = (Integer) obj;
                pg6Var.getClass();
                int intValue = num.intValue();
                if (intValue != 0) {
                    if (intValue != 1) {
                        if (intValue == 2) {
                            Utilities.d.c(new gg6(pg6Var, (byte) 3));
                            return;
                        }
                        return;
                    }
                    Utilities.d.c(new jg6(pg6Var, num, (byte) 0));
                    return;
                }
                Utilities.d.c(new agc((byte) 25, pg6Var, true));
                return;
        }
    }
}
