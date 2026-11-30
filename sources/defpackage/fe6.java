package defpackage;

import android.location.Location;
import org.telegram.messenger.Utilities;
public final class fe6 implements yt2 {
    public final byte a;
    public final me6 b;

    public fe6(me6 me6Var, byte b) {
        this.a = b;
        this.b = me6Var;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        me6 me6Var = this.b;
        switch (b) {
            case 0:
                me6Var.m((Location) obj);
                return;
            default:
                Integer num = (Integer) obj;
                me6Var.getClass();
                int intValue = num.intValue();
                if (intValue != 0) {
                    if (intValue != 1) {
                        if (intValue == 2) {
                            Utilities.d.c(new de6(me6Var, (byte) 3));
                            return;
                        }
                        return;
                    }
                    Utilities.d.c(new ge6(me6Var, num, (byte) 0));
                    return;
                }
                Utilities.d.c(new odc((byte) 25, me6Var, true));
                return;
        }
    }
}
