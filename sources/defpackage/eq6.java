package defpackage;

import android.location.Location;
import org.telegram.messenger.Utilities;
public final class eq6 implements gy2 {
    public final byte a;
    public final lq6 b;

    public eq6(lq6 lq6Var, byte b) {
        this.a = b;
        this.b = lq6Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        lq6 lq6Var = this.b;
        switch (b) {
            case 0:
                lq6Var.m((Location) obj);
                return;
            default:
                Integer num = (Integer) obj;
                lq6Var.getClass();
                int intValue = num.intValue();
                if (intValue != 0) {
                    if (intValue != 1) {
                        if (intValue == 2) {
                            Utilities.d.b(new cq6(lq6Var, (byte) 3));
                            return;
                        }
                        return;
                    }
                    Utilities.d.b(new fq6(lq6Var, num, (byte) 0));
                    return;
                }
                Utilities.d.b(new lfe((byte) 25, lq6Var, true));
                return;
        }
    }
}
