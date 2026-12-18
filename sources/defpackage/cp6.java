package defpackage;

import android.location.Location;
import org.telegram.messenger.Utilities;
public final class cp6 implements lx2 {
    public final byte a;
    public final jp6 b;

    public cp6(jp6 jp6Var, byte b) {
        this.a = b;
        this.b = jp6Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        jp6 jp6Var = this.b;
        switch (b) {
            case 0:
                jp6Var.m((Location) obj);
                return;
            default:
                Integer num = (Integer) obj;
                jp6Var.getClass();
                int intValue = num.intValue();
                if (intValue != 0) {
                    if (intValue != 1) {
                        if (intValue == 2) {
                            Utilities.d.b(new ap6(jp6Var, (byte) 3));
                            return;
                        }
                        return;
                    }
                    Utilities.d.b(new dp6(jp6Var, num, (byte) 0));
                    return;
                }
                Utilities.d.b(new ytc((byte) 25, jp6Var, true));
                return;
        }
    }
}
