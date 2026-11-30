package defpackage;

import android.location.Location;
import org.telegram.messenger.Utilities;
public final class kf6 implements yt2 {
    public final byte a;
    public final rf6 b;

    public kf6(rf6 rf6Var, byte b) {
        this.a = b;
        this.b = rf6Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        rf6 rf6Var = this.b;
        switch (b) {
            case 0:
                rf6Var.m((Location) obj);
                return;
            default:
                Integer num = (Integer) obj;
                rf6Var.getClass();
                int intValue = num.intValue();
                if (intValue != 0) {
                    if (intValue != 1) {
                        if (intValue == 2) {
                            Utilities.d.c(new if6(rf6Var, (byte) 3));
                            return;
                        }
                        return;
                    }
                    Utilities.d.c(new lf6(rf6Var, num, (byte) 0));
                    return;
                }
                Utilities.d.c(new vec((byte) 25, rf6Var, true));
                return;
        }
    }
}
