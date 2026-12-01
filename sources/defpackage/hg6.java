package defpackage;

import android.location.Location;
import org.telegram.messenger.Utilities;
public final class hg6 implements su2 {
    public final byte a;
    public final og6 b;

    public hg6(og6 og6Var, byte b) {
        this.a = b;
        this.b = og6Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        og6 og6Var = this.b;
        switch (b) {
            case 0:
                og6Var.m((Location) obj);
                return;
            default:
                Integer num = (Integer) obj;
                og6Var.getClass();
                int intValue = num.intValue();
                if (intValue != 0) {
                    if (intValue != 1) {
                        if (intValue == 2) {
                            Utilities.d.c(new fg6(og6Var, (byte) 3));
                            return;
                        }
                        return;
                    }
                    Utilities.d.c(new ig6(og6Var, num, (byte) 0));
                    return;
                }
                Utilities.d.c(new xfc((byte) 25, og6Var, true));
                return;
        }
    }
}
