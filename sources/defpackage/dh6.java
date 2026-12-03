package defpackage;

import android.location.Location;
import org.telegram.messenger.Utilities;
public final class dh6 implements mv2 {
    public final byte a;
    public final kh6 b;

    public dh6(kh6 kh6Var, byte b) {
        this.a = b;
        this.b = kh6Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        kh6 kh6Var = this.b;
        switch (b) {
            case 0:
                kh6Var.m((Location) obj);
                return;
            default:
                Integer num = (Integer) obj;
                kh6Var.getClass();
                int intValue = num.intValue();
                if (intValue != 0) {
                    if (intValue != 1) {
                        if (intValue == 2) {
                            Utilities.d.b(new bh6(kh6Var, (byte) 3));
                            return;
                        }
                        return;
                    }
                    Utilities.d.b(new eh6(kh6Var, num, (byte) 0));
                    return;
                }
                Utilities.d.b(new xgc((byte) 25, kh6Var, true));
                return;
        }
    }
}
