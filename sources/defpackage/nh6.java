package defpackage;

import android.location.Location;
import org.telegram.messenger.Utilities;
public final class nh6 implements lv2 {
    public final byte a;
    public final uh6 b;

    public nh6(uh6 uh6Var, byte b) {
        this.a = b;
        this.b = uh6Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        uh6 uh6Var = this.b;
        switch (b) {
            case 0:
                uh6Var.m((Location) obj);
                return;
            default:
                Integer num = (Integer) obj;
                uh6Var.getClass();
                int intValue = num.intValue();
                if (intValue != 0) {
                    if (intValue != 1) {
                        if (intValue == 2) {
                            Utilities.d.b(new lh6(uh6Var, (byte) 3));
                            return;
                        }
                        return;
                    }
                    Utilities.d.b(new oh6(uh6Var, num, (byte) 0));
                    return;
                }
                Utilities.d.b(new mic((byte) 25, uh6Var, true));
                return;
        }
    }
}
