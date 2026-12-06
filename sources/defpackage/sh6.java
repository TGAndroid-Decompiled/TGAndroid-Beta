package defpackage;

import android.location.Location;
import org.telegram.messenger.Utilities;
public final class sh6 implements pv2 {
    public final byte a;
    public final zh6 b;

    public sh6(zh6 zh6Var, byte b) {
        this.a = b;
        this.b = zh6Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        zh6 zh6Var = this.b;
        switch (b) {
            case 0:
                zh6Var.m((Location) obj);
                return;
            default:
                Integer num = (Integer) obj;
                zh6Var.getClass();
                int intValue = num.intValue();
                if (intValue != 0) {
                    if (intValue != 1) {
                        if (intValue == 2) {
                            Utilities.d.b(new qh6(zh6Var, (byte) 3));
                            return;
                        }
                        return;
                    }
                    Utilities.d.b(new th6(zh6Var, num, (byte) 0));
                    return;
                }
                Utilities.d.b(new tic((byte) 25, zh6Var, true));
                return;
        }
    }
}
